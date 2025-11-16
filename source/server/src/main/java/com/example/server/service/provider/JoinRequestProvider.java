package com.example.server.service.provider;

import com.example.server.entity.JoinRequestEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.repository.JoinRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JoinRequestProvider {
    private final JoinRequestRepository joinRequestRepository;

    public JoinRequestEntity getById(Long  id) {
        return joinRequestRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
