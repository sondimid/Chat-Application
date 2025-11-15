package com.example.server.DTOs.request;

import lombok.Data;

import java.util.List;

@Data
public class UpdatePermissionReq {
    private Long id;

    private String name;

    private List<Long> roleIds;
}
