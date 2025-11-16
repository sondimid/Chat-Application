package com.example.server.utils.cookieutils;

import com.example.server.DTOs.Response.Response;
import com.example.server.enums.TokenType;
import com.example.server.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.Arrays;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CookieUtils {
    private final JwtService jwtService;

    public ResponseCookie genTokenCookie(String token, TokenType tokenType){
        Long exp = null;
        try {
            exp = jwtService.getExpires(token);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        int cookieMaxAge = (int) (exp / 1000);
        if(cookieMaxAge < 0)
            cookieMaxAge = 0;

        ResponseCookie cookie = ResponseCookie.from(tokenType.name(), token)
                .sameSite("None")
                .secure(true)
                .maxAge(cookieMaxAge)
                .path("/")
                .httpOnly(true).build();
        return cookie;
    }

    public void invalidCookie(Cookie cookie, HttpServletResponse response) {
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
    }

    public Optional<Cookie> getTokenCookie(HttpServletRequest request, TokenType tokenType) {
        return Arrays.stream(request.getCookies()).filter(cookie -> cookie.getName().equals(tokenType.name())).findFirst();
    }

}
