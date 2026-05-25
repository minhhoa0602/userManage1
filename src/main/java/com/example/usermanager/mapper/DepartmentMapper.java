package com.example.usermanager.mapper;

import com.example.usermanager.dto.request.department.DepartmentCreateRequest;
import com.example.usermanager.dto.request.department.DepartmentUpdateRequest;
import com.example.usermanager.dto.response.DepartmentRes;
import com.example.usermanager.entity.Departments;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import javax.swing.text.html.parser.ContentModel;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    DepartmentRes toDepartmentRes (Departments departments);
    List<DepartmentRes> toDepartmentResList (List<Departments> departments);
    Departments createDepartment (DepartmentCreateRequest departmentCreateRequest);
    void updateEntityFromDto (DepartmentUpdateRequest request, @MappingTarget Departments entity);
}
