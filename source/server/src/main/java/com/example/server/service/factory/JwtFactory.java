package com.example.server.service.factory;

import com.example.server.DTOs.response.TokenResponse;
import com.example.server.entity.UserEntity;
import com.example.server.enums.TokenType;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.service.JwtService;
import com.example.server.utils.CookieUtils.CookieUtils;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtFactory {
    private final JwtService jwtService;
    private final CookieUtils cookieUtils;

    public TokenResponse createToken(UserEntity userEntity,
                                     HttpServletResponse response,
                                     Authentication authentication) {
        if(authentication.isAuthenticated()) {
            String accessToken = jwtService.generateToken(userEntity);
            String refreshToken = jwtService.generateRefreshToken(userEntity);
            ResponseCookie cookieAccess = cookieUtils.genTokenCookie(accessToken, TokenType.ACCESS);
            ResponseCookie cookieRefresh = cookieUtils.genTokenCookie(refreshToken, TokenType.REFRESH);
            response.addHeader(HttpHeaders.SET_COOKIE, cookieAccess.toString());
            response.addHeader(HttpHeaders.SET_COOKIE, cookieRefresh.toString());

            return TokenResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken)
                    .build();
        }
        throw new AppException(ErrorCode.USERNAME_PASSWORD_INVALID);
    }
}
