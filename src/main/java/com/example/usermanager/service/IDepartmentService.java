package com.example.usermanager.service;

import com.example.usermanager.dto.request.department.DepartmentCreateRequest;
import com.example.usermanager.dto.request.department.DepartmentFilter;
import com.example.usermanager.dto.request.department.DepartmentUpdateRequest;
import com.example.usermanager.dto.response.DepartmentRes;
import com.example.usermanager.entity.Departments;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

public interface IDepartmentService {
    @Transactional(readOnly = true)
    List<DepartmentRes> getAllDepartments();

    @Transactional
    DepartmentRes createDepartment(DepartmentCreateRequest department);

    @Transactional
    DepartmentRes updateDepartment(DepartmentUpdateRequest department, Integer id);

    @Transactional
    void deleteDepartment (Integer id);

    @Transactional(readOnly = true)
    DepartmentRes getDepartmentById(Integer id);

    @Transactional(readOnly = true)
    List<DepartmentRes> find(String name, LocalDate fromDate, LocalDate toDate);

    @Transactional(readOnly = true)
    List<DepartmentRes> search(DepartmentFilter departmentFilter);
}
