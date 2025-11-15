package com.example.server.mapper;

import com.example.server.DTOs.request.CreateRoleReq;
import com.example.server.DTOs.response.RoleResponse;
import com.example.server.entity.RoleEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleEntity toRoleEntity(CreateRoleReq role);

    RoleResponse toRoleResponse(RoleEntity role);
}
