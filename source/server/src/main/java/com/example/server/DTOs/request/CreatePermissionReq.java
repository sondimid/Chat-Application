package com.example.server.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatePermissionReq {
    @NotBlank
    private String name;

    private String description;
}
