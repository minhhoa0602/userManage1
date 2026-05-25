package com.example.usermanager.controller;

import com.example.usermanager.common.BaseResponse;
import com.example.usermanager.dto.request.department.DepartmentCreateRequest;
import com.example.usermanager.dto.request.department.DepartmentFilter;
import com.example.usermanager.dto.request.department.DepartmentUpdateRequest;
import com.example.usermanager.dto.response.DepartmentRes;
import com.example.usermanager.entity.Departments;
import com.example.usermanager.service.IDepartmentService;
import com.example.usermanager.specification.DepartmentSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final IDepartmentService departmentService;

    @GetMapping
    public List<DepartmentRes> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @PostMapping
    public DepartmentRes createDepartment(@RequestBody DepartmentCreateRequest department) {
        return departmentService.createDepartment(department);
    }

    @PutMapping("/{id}")
    public DepartmentRes updateDepartment (@RequestBody DepartmentUpdateRequest department,
                                         @PathVariable Integer id) {
        return departmentService.updateDepartment(department, id);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment (@PathVariable Integer id) {
        departmentService.deleteDepartment(id);
    }

    @GetMapping("/{id}")
    public DepartmentRes getDepartmentById(@PathVariable Integer id) {
        return departmentService.getDepartmentById(id);
    }

    @GetMapping("/find")
    public ResponseEntity<BaseResponse<List<DepartmentRes>>> find(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(new BaseResponse<>(departmentService.find(name, fromDate, toDate),"successfully"));
    }

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<List<DepartmentRes>>> search(DepartmentFilter departmentFilter){
        return ResponseEntity.ok(new BaseResponse<>(departmentService.search(departmentFilter),"successfully"));
    }
}
