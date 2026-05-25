package com.example.usermanager.dto.request;
import com.example.usermanager.entity.Departments;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateRequest {

    @NotBlank(message = "Username không được để trống")
    private String username;

    @NotBlank(message = "password không được để trống")
    private String password;

    private String firstName;

    private String lastName;

    private String role;

    private Integer departmentId;

}
