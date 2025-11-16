package com.example.server.service;

import com.example.server.entity.UserEntity;
import com.example.server.enums.TokenType;

import java.text.ParseException;

public interface JwtService {
    String generateToken(UserEntity user);

    Boolean validateToken(String token, TokenType type, UserEntity user);

    Object getClaim(String scope, String token) throws ParseException;

    Long getExpires(String token) throws ParseException;

    String generateRefreshToken(UserEntity user);

    String getUsername(String token);


}
