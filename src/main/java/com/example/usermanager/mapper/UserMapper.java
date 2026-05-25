package com.example.usermanager.mapper;

import com.example.usermanager.dto.request.UserCreateRequest;
import com.example.usermanager.dto.request.UserUpdateRequest;
import com.example.usermanager.dto.response.UserRes;
import com.example.usermanager.entity.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    //bien doi user sang userRes
    @Mapping(target = "departmentName", source = "department.name")
    @Mapping(target = "departmentId", source = "department.id")
    UserRes toUserRes(Users user);

    List<UserRes> toUserResList(List<Users> users);

    //bien doi UserRequest sang Users
    @Mapping(target = "department.id", source = "departmentId")
    Users fromCreate(UserCreateRequest userCreateRequest);

    //ghi đè lên dùng cho cập nhập
    @Mapping(target = "department.id", source = "departmentId")
    void updateEntityFromDto(UserUpdateRequest request, @MappingTarget Users entity);


}
