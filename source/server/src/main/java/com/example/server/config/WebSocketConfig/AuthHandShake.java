package com.example.server.config.WebSocketConfig;

import com.example.server.entity.UserEntity;
import com.example.server.enums.TokenType;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.service.JwtService;
import com.example.server.service.provider.UserProvider;
import com.example.server.utils.CookieUtils.CookieUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class AuthHandShake implements HandshakeInterceptor {

    private final CookieUtils cookieUtils;
    private final JwtService jwtService;
    private final UserProvider userProvider;

    @Override
    public boolean beforeHandshake(ServerHttpRequest request,
                                   ServerHttpResponse response,
                                   WebSocketHandler wsHandler,
                                   Map<String, Object> attributes) throws Exception {
        if (request instanceof ServletServerHttpRequest servletRequest) {
            HttpServletRequest httpRequest = servletRequest.getServletRequest();

            Cookie accessCookie = cookieUtils.getTokenCookie(httpRequest, TokenType.ACCESS)
                    .orElseThrow(() -> new AppException(ErrorCode.UNAUTHENTICATED));

            String accessToken = accessCookie.getValue();
            UserEntity user = userProvider.getByUsername(jwtService.getUsername(accessToken));
            jwtService.validateToken(accessToken, TokenType.ACCESS, user);

            attributes.put("username", user.getUsername());
        }

        return true;

    }

    @Override
    public void afterHandshake(ServerHttpRequest request,
                               ServerHttpResponse response,
                               WebSocketHandler wsHandler,
                               Exception exception) {
    }
}
