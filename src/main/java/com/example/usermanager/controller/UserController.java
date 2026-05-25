package com.example.usermanager.controller;

import com.example.usermanager.common.BaseResponse;
import com.example.usermanager.common.Metadata;
import com.example.usermanager.dto.request.LogoutRequest;
import com.example.usermanager.dto.request.UserCreateRequest;
import com.example.usermanager.dto.request.UserFilter;
import com.example.usermanager.dto.request.UserUpdateRequest;
import com.example.usermanager.dto.response.UserRes;
import com.example.usermanager.entity.Departments;
import com.example.usermanager.entity.Users;
import com.example.usermanager.service.IUserService;
import com.example.usermanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaseResponse<List<UserRes>>> getAllUsers(Pageable pageable) {
        Page<UserRes> userPage = userService.getAllUsers(pageable);
        return ResponseEntity.ok(BaseResponse.toPage(null, "get all success", userPage));
    }


    @PostMapping
    public ResponseEntity<BaseResponse<UserRes>> createUser(@Valid @RequestBody UserCreateRequest user) {
        //201
        return ResponseEntity.status(HttpStatus.CREATED ).body(new BaseResponse<>(userService.createUser(user),"User created successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<UserRes>> updateUser (@Valid @RequestBody UserUpdateRequest user, @PathVariable Integer id) {

        return ResponseEntity.ok(new BaseResponse<>(userService.updateUser(id, user),"User updated successfully"));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> delete(@PathVariable Integer id) {
        //204
        userService.delete(id);
       return ResponseEntity.ok(new BaseResponse<>( null,"User deleted successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<UserRes>> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(userService.getUserById(id), "Get user by ID successfully"));
    }

    @GetMapping("/find-by-name")
    public ResponseEntity<BaseResponse <List<UserRes>>> findByName (@RequestParam String name) {
        return ResponseEntity.ok(new BaseResponse<>(userService.findByName(name),"Get user by name successfully"));
    }

    @GetMapping("/find")
    public ResponseEntity<BaseResponse <List<UserRes>>> findA(
            @RequestParam(required = false) String userName ,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String role) {
        return ResponseEntity.ok(new BaseResponse<>(userService.find(userName, name, role),"Get user by request successfully"));
    }

    //api tim kiem department theo name va created.date kieu du lieu la date
    //api tim kiem users theo departmentname
    //10 thang test suy ra ban chat cau lenh sql
    @GetMapping("/findByDepartmentName")
    public ResponseEntity<BaseResponse <List<UserRes>>> findByDepartmentName(@RequestParam String departmentName) {
        return ResponseEntity.ok(new BaseResponse<>(userService.findByDepartmentName(departmentName),"Get user by department name successfully"));
    }

    @GetMapping("/findDate")
    public ResponseEntity<BaseResponse<List<UserRes>>> findDate(@RequestParam Instant fromDate,
                                                              @RequestParam Instant toDate) {
        // yyyy-MM-dd HH:mm:ss
        return null;
    }

    @GetMapping("/seach")
    public ResponseEntity<BaseResponse<List<UserRes>>> seach(UserFilter userFilter) {
        return ResponseEntity.ok(new BaseResponse<>(userService.seach(userFilter),"successfully"));

    }

    //page,size
    //size: kich thuoc cua 1 trang
    //page: so thu tu trang
    //vd voi getALL

    //model-mapper runtime
    //mapstrucs complietime

    @PostMapping("/logout")
    public ResponseEntity<BaseResponse<UserRes>> Login(@RequestBody LogoutRequest logoutRequest) {
        return null;
    }
}
