package com.example.server.service.Impl;


import com.example.server.DTOs.request.CreateRoleReq;
import com.example.server.DTOs.response.RoleResponse;
import com.example.server.entity.RoleEntity;
import com.example.server.mapper.RoleMapper;
import com.example.server.repository.RoleRepository;
import com.example.server.service.RoleService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponse createRole(CreateRoleReq role) {
        RoleEntity roleEntity = roleMapper.toRoleEntity(role);
        return roleMapper.toRoleResponse(roleRepository.save(roleEntity));
    }

    @Override
    public RoleResponse updateRole(CreateRoleReq role) {
        return null;
    }

    @Override
    public RoleResponse deleteRole(Long id) {
        return null;
    }

    @Override
    public List<RoleResponse> getAllRoles() {
        return null;
    }
}
