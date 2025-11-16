package com.example.server.service.provider;

import com.example.server.entity.InvitationEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.repository.InvitationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InvitationProvider {
    private final InvitationRepository invitationRepository;

    public InvitationEntity getInvitationById(Long  id) {
        return invitationRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
