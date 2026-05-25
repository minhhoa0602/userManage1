package com.example.usermanager.dto.response;

import com.example.usermanager.entity.Departments;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRes {
    private Integer id;
    private String username;
    private String firstName;
    private String lastName;
    private String role;
    private Integer departmentId;
    private String departmentName;
}
