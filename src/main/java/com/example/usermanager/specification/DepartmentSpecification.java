package com.example.usermanager.specification;

import com.example.usermanager.entity.Departments;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.Specification;

import java.time.Instant;
import java.time.LocalDateTime;


public class DepartmentSpecification {
    public static Specification<Departments> findByDepartmentId(int departmentId) {
        return (root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("id"), departmentId);
        };
    }
    public static Specification<Departments> findByDepartmentNameLike(String departmentName) {
        return (root, query, criteriaBuilder) -> {
            return criteriaBuilder.like(root.get("name"), "%" + departmentName + "%");
        };
    }
    public static Specification<Departments> findByFromDate(Instant fromDate) {
        return ((root, query, criteriaBuilder) -> {
          return criteriaBuilder.greaterThanOrEqualTo(root.get("createdDate"), fromDate);
        });
    }
    public static Specification<Departments> findByToDate(Instant toDate) {
        return ((root, query, criteriaBuilder) -> {
            return criteriaBuilder.lessThanOrEqualTo(root.get("createdDate"), toDate);
        });
    }
}
