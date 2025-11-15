package com.example.server.controller;

import com.example.server.DTOs.request.CreateRoleReq;
import com.example.server.DTOs.response.ResponseUtil;
import com.example.server.enums.Message;
import com.example.server.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("${api.prefix}/role")
@RequiredArgsConstructor
public class RoleController {
    private final RoleService roleService;

    @PostMapping
    Object createRole(@RequestBody CreateRoleReq createRoleReq) {
        return ResponseUtil.buildResponse(HttpStatus.CREATED, Message.CREATE_SUCCESS, roleService.createRole(createRoleReq));
    }

}
