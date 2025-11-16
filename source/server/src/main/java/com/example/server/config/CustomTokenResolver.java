package com.example.server.config;

import com.example.server.enums.TokenType;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.server.resource.web.BearerTokenResolver;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.Arrays;

@Slf4j
@Component
public class CustomTokenResolver implements BearerTokenResolver {
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    @Override
    public String resolve(HttpServletRequest request) {
        String path = request.getRequestURI();
        if(Arrays.stream(SecurityConfig.publicEndpoints).anyMatch(publicPath -> antPathMatcher.match(publicPath, path))){
            return null;
        }
        log.info("Starting get access token...........");
        if(request.getCookies() != null) {
            String accessToken = Arrays.stream(request.getCookies())
                    .filter(c -> c.getName().equals(TokenType.ACCESS.name()))
                    .findFirst()
                    .map(Cookie::getValue)
                    .orElse(null);
            if(accessToken != null && !accessToken.isEmpty()) {
                log.info("Get access token from cookie successfully...........");
                return accessToken;
            }
        }
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            log.info("Get access token from header successfully...........");
            return authHeader.substring(7);
        }
        log.info("Get access token fail...............");
        return null;

    }
}
