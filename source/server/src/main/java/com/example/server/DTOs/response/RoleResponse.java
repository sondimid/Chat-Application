package com.example.server.DTOs.response;

import lombok.*;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RoleResponse {
    private Long id;
    private String name;
    private String description;

    private Set<PermissionResponse> permissions;
}
