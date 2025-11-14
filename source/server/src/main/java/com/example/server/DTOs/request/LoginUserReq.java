package com.example.server.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
public class LoginUserReq {
    @NotBlank
    private String username;

    @NotBlank
    private String password;
}
