package com.example.server.service.Impl;

import com.example.server.entity.UserEntity;
import com.example.server.enums.TokenType;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.repository.UserRepository;
import com.example.server.service.JwtService;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
public class JwtServiceImpl implements JwtService {
    private final UserRepository userRepository;

    @Value("${jwt.secret}")
    String key;
    @Value("${jwt.refresh}")
    String refreshKey;

    @Override
    public String generateToken(UserEntity user) {
        JWSHeader jwsHeader = new JWSHeader(JWSAlgorithm.HS256);

        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .claim("scope", buildScope(user))
                .claim("token_version", user.getTokenVersion())
                .issuer("sondimid")
                .issueTime(new Date())
                .expirationTime(new Date(System.currentTimeMillis() + 1000 * 10 * 60 * 100))
                .build();

        Payload payload = new Payload(jwtClaimsSet.toJSONObject());

        JWSObject jwsObject = new JWSObject(jwsHeader, payload);
        try {
            jwsObject.sign(new MACSigner(key.getBytes()));
        } catch (JOSEException e) {
            throw new AppException(ErrorCode.INVALID_TOKEN);
        }
        return jwsObject.serialize();
    }

    @Override
    public Boolean validateToken(String token, TokenType tokenType, UserEntity user) {
        try {
            JWSVerifier verifier;
            if(tokenType.equals(TokenType.ACCESS))
                verifier = new MACVerifier(key.getBytes());
            else
                verifier = new MACVerifier(refreshKey.getBytes());

            SignedJWT signedJWT = SignedJWT.parse(token);
            Long tokenVersion = (Long) getClaim("token_version", token);
            return signedJWT.verify(verifier) && Objects.equals(user.getTokenVersion(), tokenVersion);

        } catch (JOSEException | ParseException e) {
            throw new AppException(ErrorCode.INVALID_TOKEN);
        }
    }

    @Override
    public Object getClaim(String scope, String token) throws ParseException {
        SignedJWT signedJWT = SignedJWT.parse(token);
        return signedJWT.getJWTClaimsSet().getClaim(scope);
    }

    @Override
    public Long getExpires(String token) throws ParseException {
        SignedJWT signedJWT = SignedJWT.parse(token);
        Instant instant = signedJWT.getJWTClaimsSet().getExpirationTime().toInstant();
        return instant.toEpochMilli() - Instant.now().toEpochMilli();
    }

    @Override
    public String generateRefreshToken(UserEntity user){
        JWSHeader jwsHeader = new JWSHeader(JWSAlgorithm.HS256);
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .issuer("sondimid")
                .subject(user.getUsername())
                .claim("token_version", user.getTokenVersion())
                .issueTime(new Date())
                .expirationTime(new Date(System.currentTimeMillis() + 24 * 3600 * 1000)).build();
        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(jwsHeader, payload);
        try {
            jwsObject.sign(new MACSigner(refreshKey.getBytes()));
        } catch (JOSEException e) {
            throw new RuntimeException(e);
        }
        return jwsObject.serialize();
    }

    @Override
    public String getUsername(String token)  {
        try {
            SignedJWT signedJWT = SignedJWT.parse(token);
            return signedJWT.getJWTClaimsSet().getSubject();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }

    private List<String> buildScope(UserEntity userEntity) {
        List<String> scopes = new ArrayList<>();
        userEntity.getRoles().forEach(role -> {
            scopes.add(role.getName());
        });
        return scopes;
    }
}
