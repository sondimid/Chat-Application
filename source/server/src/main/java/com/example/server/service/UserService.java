package com.example.server.service;

import com.example.server.DTOs.request.CreateImageReq;
import com.example.server.DTOs.request.ChangePasswordUserReq;
import com.example.server.DTOs.request.CreateUserReq;
import com.example.server.DTOs.request.LoginUserReq;
import com.example.server.DTOs.response.TokenResponse;
import com.example.server.DTOs.response.UserResponse;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.KeyLengthException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.domain.Pageable;


import java.text.ParseException;
import java.util.List;

public interface UserService {
    TokenResponse login(LoginUserReq user, HttpServletResponse response) throws JOSEException, ParseException;

    void logout(HttpServletRequest request, HttpServletResponse response) throws ParseException;

    void changePassword(ChangePasswordUserReq changePasswordUserReq, HttpServletRequest request, HttpServletResponse response);

    TokenResponse refreshToken(HttpServletRequest request, HttpServletResponse response) throws ParseException, KeyLengthException;

    UserResponse createUser(CreateUserReq createUserReq);

    String uploadAvatar(CreateImageReq createImageReq);

    UserResponse getUser();

    List<UserResponse> getByUserNameContaining(String username, Pageable pageable);

    UserResponse getUserById(Long id);

    String findUsernameById(Long receiverId);
}
