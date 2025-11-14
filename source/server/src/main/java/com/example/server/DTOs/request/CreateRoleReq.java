package com.example.server.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
public class CreateRoleReq {
    @NotBlank
    String name;
    String description;
}
