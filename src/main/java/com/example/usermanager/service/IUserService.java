package com.example.usermanager.service;

import com.example.usermanager.dto.request.UserCreateRequest;
import com.example.usermanager.dto.request.UserFilter;
import com.example.usermanager.dto.request.UserUpdateRequest;
import com.example.usermanager.dto.response.UserRes;
import com.example.usermanager.entity.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface IUserService {

    @Transactional(readOnly = true)
    Page<UserRes> getAllUsers(Pageable pageable);

    @Transactional
    UserRes createUser(UserCreateRequest user);

    @Transactional
    UserRes updateUser(Integer id, UserUpdateRequest user);

    @Transactional
    void delete(Integer id);

    @Transactional(readOnly = true)
    UserRes getUserById(Integer id);

    @Transactional(readOnly = true)
    List<UserRes> findByName (String name);

    @Transactional(readOnly = true)
    List<UserRes> find (String userName, String name, String role);

    @Transactional(readOnly = true)
    List<UserRes> findByDepartmentName ( String departmentName);

    @Transactional(readOnly = true)
    List<UserRes> seach(UserFilter userFilter);

}
