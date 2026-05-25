package com.example.usermanager.specification;

import com.example.usermanager.entity.Users;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {
    public static Specification<Users> findByUserNameLike(String username) {
        return (root, query, builder) -> {
            return builder.like(root.get("username"), "%" + username + "%");
        };
    }

    public static Specification<Users> findByFristNameLike(String firstName) {
        return (root, query, builder) -> {
            return builder.like(root.get("firstName"), "%" + firstName + "%");
        };
    }

    public static Specification<Users> findByLastNameLike(String lastName) {
        return (root, query, builder) -> {
            return builder.like(root.get("lastName"), "%" + lastName + "%");
        };
    }

    public static Specification<Users> findByRole(String role) {
        return (root, query, builder) -> {
            return builder.equal(root.get("role"), role );
        };
    }
}
