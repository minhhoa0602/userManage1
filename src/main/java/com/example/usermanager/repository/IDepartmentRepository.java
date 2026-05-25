package com.example.usermanager.repository;

import com.example.usermanager.entity.Departments;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface IDepartmentRepository extends JpaRepository<Departments, Integer>, JpaSpecificationExecutor<Departments> {
    Departments findByName(String name);

    @Query("SELECT d " +
            "FROM Departments d " +
            "WHERE " +
            "(:name IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%') )) AND " +
            "(:fromDate IS NULL OR d.createdDate >= :fromDate) AND " +
            "(:toDate IS NULL OR d.createdDate <= :toDate) ")
    List<Departments> find(@Param("name") String name,
                           @Param("fromDate") LocalDateTime fromDate,
                           @Param("toDate") LocalDateTime toDate);

    //c1
    @Query("SELECT d " +
            "FROM Departments d " +
            "JOIN FETCH d.users")
    List<Departments> findAll1();

    //c2
//    @EntityGraph(attributePaths = {"users"})
//    List<Departments> findAll2();
}
