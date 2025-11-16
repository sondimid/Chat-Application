package com.example.server.service.provider;

import com.example.server.entity.UserEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class UserProvider {
    private final UserRepository userRepository;

    public Set<UserEntity> getUsers(Set<Long> ids) {
        Set<UserEntity> users = userRepository.findByIdIn(ids);
        if (users.isEmpty()) {
            throw new AppException(ErrorCode.USER_NOT_EXISTED);
        }
        return users;

    }

    public UserEntity getById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

    public UserEntity getByAuthentication(){
        UserEntity userPrincipal = (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(userPrincipal.getId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

    public UserEntity getByUsername(String username){
        return  userRepository.findByUsername(username)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

    public UserEntity getByAccessor(StompHeaderAccessor accessor){
        Map<String, Object> attributes = accessor.getSessionAttributes();
        return userRepository.findByUsernameWithRolesAndPermissions(attributes.get("username").toString())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }
}
