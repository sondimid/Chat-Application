package com.example.server.service.validator;

import com.example.server.entity.UserEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class UserValidator {
    private final UserRepository userRepository;

    public Set<UserEntity> validateAndGetUser(Set<Long > ids){
        Set<UserEntity> users = userRepository.findByIdIn(ids);
        if (users.isEmpty()) {
            throw new AppException(ErrorCode.USER_NOT_EXISTED);
        }
        return users;

    }

    public void validateUser(Long  id){
        if(userRepository.existsById(id)) {
            throw new AppException(ErrorCode.USER_NOT_EXISTED);
        }
    }
}
