package com.example.server.Controller;

import com.example.server.DTOs.Request.CreateRoleReq;
import com.example.server.DTOs.Response.ResponseUtil;
import com.example.server.Enums.Message;
import com.example.server.Service.RoleService;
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
