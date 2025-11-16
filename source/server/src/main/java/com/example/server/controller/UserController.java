package com.example.server.controller;

import com.example.server.DTOs.request.CreateImageReq;
import com.example.server.DTOs.request.ChangePasswordUserReq;
import com.example.server.DTOs.request.CreateUserReq;
import com.example.server.DTOs.request.LoginUserReq;
import com.example.server.DTOs.response.ResponseUtil;
import com.example.server.entity.UserEntity;
import com.example.server.enums.Message;
import com.example.server.enums.TokenType;
import com.example.server.service.JwtService;
import com.example.server.service.UserService;
import com.example.server.service.provider.UserProvider;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.KeyLengthException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.Arrays;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/user")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;
    private final UserProvider userProvider;

    @PostMapping("/register")
    public Object register(@RequestBody CreateUserReq createUserReq) {
        return ResponseUtil.buildResponse(
                HttpStatus.CREATED,
                Message.CREATE_SUCCESS,
                userService.createUser(createUserReq)
        );
    }

    @PostMapping("/login")
    public Object login(@RequestBody LoginUserReq user, HttpServletResponse response)
            throws JOSEException, ParseException {
        return ResponseUtil.buildResponse(
                HttpStatus.CREATED,
                Message.CREATE_SUCCESS,
                userService.login(user, response)
        );
    }

    @DeleteMapping("/logout")
    public Object logout(HttpServletRequest request, HttpServletResponse response) throws ParseException {
        userService.logout(request, response);
        return ResponseUtil.buildResponse(
                HttpStatus.ACCEPTED,
                Message.LOGOUT_SUCCESS,
                null
        );
    }

    @PreAuthorize("hasAuthority('USER_VIEW')")
    @GetMapping("")
    public Object getUser() {
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                userService.getUser()
        );
    }

    @PreAuthorize("hasAuthority('ROLE_CREATE')")
    @GetMapping("/admin")
    public Object getAdmin() {
        log.info("role: {}", SecurityContextHolder.getContext().getAuthentication().getAuthorities());
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                "ADMIN"
        );
    }

    @PutMapping("/password")
    public Object changePassword(@RequestBody ChangePasswordUserReq req,
                                 HttpServletRequest request,
                                 HttpServletResponse response) {
        userService.changePassword(req, request, response);
        return ResponseUtil.buildResponse(
                HttpStatus.ACCEPTED,
                Message.CREATE_SUCCESS,
                null
        );
    }

    @PostMapping("/refresh-token")
    public Object refreshToken(HttpServletRequest request, HttpServletResponse response)
            throws ParseException, KeyLengthException {
        return ResponseUtil.buildResponse(
                HttpStatus.CREATED,
                Message.CREATE_SUCCESS,
                userService.refreshToken(request, response)
        );
    }

    @PostMapping(value = "/avatar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Object avatar(@ModelAttribute CreateImageReq createImageReq) {
        return ResponseUtil.buildResponse(
                HttpStatus.CREATED,
                Message.CREATE_SUCCESS,
                userService.uploadAvatar(createImageReq)
        );
    }

    @GetMapping("/{id}")
    public Object getUserById(@PathVariable Long id) {
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                userService.getUserById(id)
        );
    }

    @PostMapping("/auth")
    public Object validToken(HttpServletRequest request) {
        String accessToken = Arrays.stream(request.getCookies()).filter(cookie -> cookie.getName().equals("ACCESS"))
                .findFirst().orElseThrow(() -> new AccessDeniedException("token not found")).getValue();
        UserEntity user = userProvider.getByAuthentication();

        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.RESPONSE_SUCCESS,
                jwtService.validateToken(accessToken, TokenType.ACCESS, user)
        );
    }

}
