package com.example.usermanager.dto.request.department;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class DepartmentCreateRequest {

    @NotBlank(message = "nemDepartment ko dc de trong")
    private String name;

    private LocalDateTime createdDate;
}
