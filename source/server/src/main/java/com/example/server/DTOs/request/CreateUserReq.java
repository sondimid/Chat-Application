package com.example.server.DTOs.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateUserReq {
    @NotBlank
    @Min(value = 6, message = "Username is too short")
    private String username;

    @NotBlank
    @Min(value = 6, message = "Password is too short")
    private String password;

    @NotBlank
    @Min(value = 6, message = "Confirm password is too short")
    private String confirmPassword;
}