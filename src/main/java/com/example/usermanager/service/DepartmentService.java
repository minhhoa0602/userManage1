package com.example.usermanager.service;

import com.example.usermanager.dto.request.department.DepartmentCreateRequest;
import com.example.usermanager.dto.request.department.DepartmentFilter;
import com.example.usermanager.dto.request.department.DepartmentUpdateRequest;
import com.example.usermanager.dto.response.DepartmentRes;
import com.example.usermanager.entity.Departments;
import com.example.usermanager.mapper.DepartmentMapper;
import com.example.usermanager.repository.IDepartmentRepository;
import com.example.usermanager.specification.DepartmentSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentService implements IDepartmentService {

    private final IDepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentRes> getAllDepartments() {
        List<Departments> departments = departmentRepository.findAll1();
        return departmentMapper.toDepartmentResList(departments);
    }

    @Override
    @Transactional
    public DepartmentRes createDepartment(DepartmentCreateRequest departmentCreateRequest){
        //validate du lieu
        Departments existedDepartmentByName = departmentRepository.findByName(departmentCreateRequest.getName());
        if(existedDepartmentByName != null){
            throw new RuntimeException("department da ton tai");
        }

        //convert sang department
        Departments newdepartment = departmentMapper.createDepartment(departmentCreateRequest);
        //luu
        Departments department = departmentRepository.save(newdepartment);

        return departmentMapper.toDepartmentRes(department);
    }

    @Override
    @Transactional
    public DepartmentRes updateDepartment(DepartmentUpdateRequest departmentUpdateRequest, Integer id){
        //validate du lieu
        Optional<Departments> existingDepartmentById = departmentRepository.findById(id);
        if(existingDepartmentById.isEmpty()){
            throw new RuntimeException("ko tim thay department");
        }

        Departments existedDepartment = existingDepartmentById.get();

        //ghi de
        departmentMapper.updateEntityFromDto(departmentUpdateRequest, existedDepartment);
         //luu
        Departments departments = departmentRepository.save(existedDepartment);

        return departmentMapper.toDepartmentRes(departments);
    }

    @Override
    @Transactional
    public void deleteDepartment (Integer id){
        Optional<Departments> existingDepartmentById = departmentRepository.findById(id);
        if(existingDepartmentById.isEmpty()){
            throw new RuntimeException("ko tim thay department");
        }
        departmentRepository.delete(existingDepartmentById.get());
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentRes getDepartmentById(Integer id){
        Departments departments = departmentRepository.findById(id).get();
        return departmentMapper.toDepartmentRes(departments);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentRes> find(String name, LocalDate fromDate, LocalDate toDate){

        //check name
        if(name.trim().isEmpty()){
            name = null;
        }
        //xu ly thoi gian
        LocalDateTime startOfDay = (fromDate != null) ? fromDate.atStartOfDay() : null;
        LocalDateTime endOfDay = (toDate != null) ? toDate.atTime(LocalTime.MAX) : null;

        List<Departments> department = departmentRepository.find(name, startOfDay, endOfDay);
        return departmentMapper.toDepartmentResList(department);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentRes> search(DepartmentFilter departmentFilter){
        Integer departmentId = departmentFilter.getDepartmentId();
        String departmentName = departmentFilter.getDepartmentName();
        Instant fromDate = departmentFilter.getFromDate();
        Instant toDate = departmentFilter.getToDate();

        Specification<Departments> specification= Specification.where(null);

        if(departmentId != null){
            specification=specification.and(DepartmentSpecification.findByDepartmentId(departmentId));
        }
        if(departmentName != null && !departmentName.isBlank()){
            specification=specification.and(DepartmentSpecification.findByDepartmentNameLike(departmentName));
        }
        if(fromDate != null){
            specification=specification.and(DepartmentSpecification.findByFromDate(fromDate));
        }
        if(toDate != null){
            specification=specification.and(DepartmentSpecification.findByToDate(toDate));
        }

        List<Departments> departments = departmentRepository.findAll(specification);
        return departmentMapper.toDepartmentResList(departments);
    }
}
