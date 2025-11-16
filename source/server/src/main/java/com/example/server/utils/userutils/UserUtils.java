package com.example.server.utils.userutils;

import com.example.server.DTOs.Request.ChangePasswordUserReq;
import com.example.server.entity.UserEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserUtils {
    private final PasswordEncoder passwordEncoder;

    public void validatePassword(ChangePasswordUserReq req, UserEntity userEntity) {
        if(!passwordEncoder.matches(req.getOldPassword(), userEntity.getPassword())) {
            throw new AppException(ErrorCode.INVALID_PASSWORD);
        }
        if(!req.getNewPassword().equals(req.getConfirmPassword())) {
            throw new AppException(ErrorCode.PASSWORD_NOT_MATCH);
        }
    }
}