package com.example.server.DTOs.request;


import lombok.Data;

import java.util.List;


@Data
public class UpdateRoleReq {
    private Long id;

    private String name;

    private List<Long> permissionIds;
}
