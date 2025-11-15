package com.example.server.mapper;

import com.example.server.DTOs.request.CreatePermissionReq;
import com.example.server.DTOs.response.PermissionResponse;
import com.example.server.entity.PermissionEntity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface PermissionMapper {
    PermissionEntity toPermissionEntity(CreatePermissionReq createPermissionReq);

    PermissionResponse toPermissionResponse(PermissionEntity permissionEntity);
}
