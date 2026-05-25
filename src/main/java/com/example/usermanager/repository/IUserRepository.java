package com.example.usermanager.repository;

import com.example.usermanager.dto.request.UserUpdateRequest;
import com.example.usermanager.entity.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

public interface IUserRepository extends JpaRepository<Users, Integer>, JpaSpecificationExecutor<Users> {
    Users findByUsername(String username);
    List<Users> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);

    @Query("SELECT u " +
            "FROM Users u " +
            "WHERE " +
            "(:userName IS NULL OR LOWER(u.username) LIKE LOWER(CONCAT('%', :userName, '%'))) AND " +
            "(:role IS NULL OR LOWER(u.role) = LOWER(:role) ) AND " +
            "(:name IS NULL OR LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%') ) ) ")
    List<Users> find (String userName, String name , String role);

    @Query("SELECT u " +
            "FROM Users u " +
            "JOIN u.department d " +
            "WHERE " +
            ":departmentName IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :departmentName, '%') ) ")
    List<Users> findByDepartmentName (@Param("departmentName") String departmentName);

    List<Users> findUsersByUsernameContaining(String username);
    //SELECT u1_0.* FROM users u1_0 WHERE u1_0.username LIKE %?%;
    List<Users> findUsersByUsernameAndPassword(String username, String password);
    //SELECT u.* FROM users u WHERE u.username = ? AND u.role = ?;
    List<Users> findByFirstNameOrLastName(String firstName, String lastName);
    //SELECT u1_0.* FROM users u1_0 WHERE u1_0.first_name = ? OR u1_0.last_name = ?;
    List<Users> findByFirstNameStartingWith(String prefix);
    //SELECT u1_0.* FROM users u1_0 WHERE u1_0.first_name LIKE ?%';
    List<Users> findByIdBetween(Integer minId, Integer maxId);
    //SELECT u1_0.* FROM users u1_0 WHERE u1_0.id BETWEEN ? AND ?;
    List<Users> findByIdGreaterThan(Integer id);
    //SELECT u1_0.* FROM users u1_0 WHERE u1_0.id > ?;
    List<Users> findByDepartmentIdIsNull();
    //SELECT u1_0.* FROM users u1_0 WHERE u1_0.department_id IS NULL;
    List<Users> findByRoleIn(List<String> roles);
    List<Users> findByRoleOrderByUsernameDesc(String role);
    List<Users> findByUsernameIgnoreCase(String username);

    @Query(value = "SELECT * " +
            "FROM users u " +
            "WHERE " +
            "u.first_name LIKE :firstName " +
            "OR u.last_name LIKE :lastName",nativeQuery = true)
    List<Users> findByName1 (String firstName, String lastName);

    @Query(value = "SELECT u " +
            "FROM Users u " +
            "WHERE " +
            "u.firstName LIKE :firstName " +
            "OR u.lastName LIKE :lastName")
    List<Users> findByName2 (String firstName, String lastName);

//    @Modifying
//    @Transactional
//    @Query(value = "UPDATE users u" +
//            "SET u.first_name = :#{#user.firstName}, u.last_name = :#{#user.lastName}, u.role = :#{#user.role}, u.department_id = :#{#user.departmentId} " +
//            "WHERE u.id = :id",nativeQuery = true)
//    void save1(Integer id, UserUpdateRequest user);

//    @Modifying
//    @Transactional
//    @Query(value = "UPDATE users u" +
//            "SET u.first_name = :#{#user.firstName}, u.last_name = :#{#user.lastName}, u.role = :#{#user.role}, u.department_id = :#{#user.departmentId} ",nativeQuery = true)
//    Users save1(Users user);

//    @Modifying
//    @Transactional
//    @Query(value = "UPDATE Users u " +
//            "SET u.firstName = :#{#user.firstName}, u.lastName = :#{#user.lastName}, u.role = :#{#user.role}, u.departmentId = :#{#user.departmentId} " +
//            "WHERE u.id = :id")
//    Users save2(Integer id, UserUpdateRequest user);
}
