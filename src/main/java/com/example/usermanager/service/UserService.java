package com.example.usermanager.service;

import com.example.usermanager.dto.request.UserCreateRequest;
import com.example.usermanager.dto.request.UserFilter;
import com.example.usermanager.dto.request.UserUpdateRequest;
import com.example.usermanager.dto.response.UserRes;
import com.example.usermanager.entity.Departments;
import com.example.usermanager.entity.Users;
import com.example.usermanager.exception.ApplicationErrors;
import com.example.usermanager.mapper.UserMapper;
import com.example.usermanager.repository.IDepartmentRepository;
import com.example.usermanager.repository.IUserRepository;
import com.example.usermanager.specification.UserSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Validated
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final IUserRepository userRepository;
    private final IDepartmentRepository departmentRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<UserRes> getAllUsers(Pageable pageable) {
        Page<Users> users = userRepository.findAll(pageable);
        return users.map(user -> userMapper.toUserRes(user));
    }

    @Override
    @Transactional
    public UserRes createUser(UserCreateRequest user) {
        //validate du lieu
        Users existedUserByUsername = userRepository.findByUsername(user.getUsername());
        if (existedUserByUsername != null) {
            throw ApplicationErrors.USER_EXISTED;
        }

        Departments department = null;
        if (user.getDepartmentId() !=null){
            Optional<Departments> departmentsOptional = departmentRepository.findById(user.getDepartmentId());
            if(departmentsOptional.isEmpty()){
                throw ApplicationErrors.DEPARTMENT_NOT_FOUND;
            }
            department = departmentsOptional.get();
        }

        //convert sang user
        Users newUser = userMapper.fromCreate(user);

        Users createdUser = userRepository.save(newUser);

        return userMapper.toUserRes(createdUser);
    }

    @Override
    @Transactional
    public UserRes updateUser(Integer id, UserUpdateRequest userUpdateRequest){
        //validate
        //ktra id co hop le ko
        Optional<Users> existedUser = userRepository.findById(id);
        if(existedUser.isEmpty()){
            throw ApplicationErrors.USER__NOT_FOUND;
        }
        Users user = existedUser.get();

        // Lấy thông tin từ 'userRequest' đè lên 'existedUser'
        userMapper.updateEntityFromDto(userUpdateRequest, user);

        // 4. Gọi hàm Update xuống Database->luu xuong database
        Users updateUser =  userRepository.save(user);

        // 5. Trả về kết quả cho Postman
        return userMapper.toUserRes(updateUser);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Optional<Users> existedUser = userRepository.findById(id);
        if(existedUser.isEmpty()){
            throw ApplicationErrors.USER__NOT_FOUND;
        }
        userRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public UserRes getUserById(Integer id){
        Optional<Users> existedUser = userRepository.findById(id);
        if(existedUser.isEmpty()){
            throw ApplicationErrors.USER__NOT_FOUND;
        }
        //return existedUser.get();
        Users user = existedUser.get();
        return userMapper.toUserRes(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserRes> findByName (String name){
        List<Users> users = userRepository.findByName1('%'+name+'%','%'+name+'%');
        return userMapper.toUserResList(users);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserRes> find (String userName, String name, String role){
        List<Users> users = userRepository.find(userName, name, role);
        return userMapper.toUserResList(users);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserRes> findByDepartmentName ( String departmentName){
        if(departmentName.trim().isEmpty()){
            departmentName = null;
        }
        List<Users> users = userRepository.findByDepartmentName(departmentName);
        return userMapper.toUserResList(users);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserRes> seach(UserFilter userFilter) {
        String userName = userFilter.getUsername();
        String firstName = userFilter.getFirstName();
        String lastName = userFilter.getLastName();
        String role = userFilter.getRole();

        Specification<Users> specs = Specification.where(null);

        if (userName != null && !userName.isBlank()) {
            specs = specs.and(UserSpecification.findByUserNameLike(userName));
        }
        if (firstName != null && !firstName.isBlank()) {
            specs = specs.and(UserSpecification.findByFristNameLike(firstName));
        }
        if (lastName != null && !lastName.isBlank()) {
            specs = specs.and(UserSpecification.findByLastNameLike(lastName));
        }
        if (role != null && !role.isBlank()) {
            specs = specs.and(UserSpecification.findByRole(role));
        }

         return userMapper.toUserResList(userRepository.findAll(specs));
    }
}
