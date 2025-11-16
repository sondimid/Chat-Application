package com.example.server.Config;

import com.example.server.DTOs.response.Response;
import com.example.server.enums.Status;
import com.example.server.exception.ErrorCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.jwt.JwtValidationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Date;
@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        ErrorCode errorCode = ErrorCode.UNAUTHENTICATED;

        if(authException.getCause() instanceof JwtValidationException jwtValidationException){
            boolean isExpired = jwtValidationException.getErrors().stream()
                    .anyMatch(e -> e.getDescription() != null && e.getDescription().toLowerCase().contains("expired"));
            if(isExpired){
                errorCode = ErrorCode.TOKEN_EXPIRED;
            }
        }

        Response responseError = Response.builder()
                .code(errorCode.getCode())
                .status(Status.FAILURE)
                .message(errorCode.getMessage())
                .timestamp(new Date())
                .build();

        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().write(objectMapper.writeValueAsString(responseError));
    }
}
