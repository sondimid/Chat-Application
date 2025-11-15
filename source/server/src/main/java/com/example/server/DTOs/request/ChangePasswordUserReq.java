package com.example.server.DTOs.request;

import lombok.Data;

@Data
public class ChangePasswordUserReq {
    private String oldPassword;
    private String newPassword;
    private String confirmPassword;
}
