package com.example.usermanager.dto.request.department;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentFilter {
    private Integer departmentId;
    private String departmentName;

    private Instant fromDate;

    private Instant toDate;
}
