package com.example.server.config;

import com.example.server.entity.UserEntity;
import com.example.server.exception.ErrorCode;
import com.example.server.exception.ResourceNotFoundException;
import com.example.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class CustomJwtAuthorityConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final UserRepository userRepository;
    private final RedisTemplate redisTemplate;

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        UserEntity userEntity = userRepository.findByUsernameWithRolesAndPermissions(jwt.getSubject())
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.RESOURCE_NOT_FOUND.getMessage()));
        Long tokenVersion = jwt.getClaim("token_version");
        if(!Objects.equals(userEntity.getTokenVersion(), tokenVersion)
        || Boolean.TRUE.equals(redisTemplate.hasKey(jwt.getTokenValue()))){
            throw new BadCredentialsException(ErrorCode.UNAUTHENTICATED.getMessage());
        }
        return new UsernamePasswordAuthenticationToken(userEntity, null, userEntity.getAuthorities());
    }


}
