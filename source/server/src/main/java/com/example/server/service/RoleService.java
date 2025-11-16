package com.example.server.service;

import com.example.server.DTOs.request.CreateRoleReq;
import com.example.server.DTOs.response.RoleResponse;

import java.util.List;

public interface RoleService {
    RoleResponse createRole(CreateRoleReq role);

    RoleResponse updateRole(CreateRoleReq role);

    RoleResponse deleteRole(Long id);

    List<RoleResponse> getAllRoles();

}
