package com.example.server.service.Impl;

import com.example.server.DTOs.response.SummaryUserResponse;
import com.example.server.entity.UserEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.mapper.UserMapper;
import com.example.server.repository.UserRepository;
import com.example.server.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUserServiceImpl implements AdminUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    @Override
    public void lockUser(Long userId) {
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        userEntity.setTokenVersion(userEntity.getTokenVersion() + 1); // invalid all token issued
        userEntity.setEnabled(Boolean.FALSE);
        userRepository.save(userEntity);
    }

    @Override
    public void unlockUser(Long userId) {
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        userEntity.setEnabled(Boolean.TRUE);
        userRepository.save(userEntity);
    }

    @Override
    public List<SummaryUserResponse> getAllUsers() {
        return userMapper.toSummaryUserResponseList(userRepository.findAll());
    }
}
