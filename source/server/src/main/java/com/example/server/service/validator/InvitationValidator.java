package com.example.server.service.validator;

import com.example.server.entity.InvitationEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.RequestStatus;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import org.springframework.stereotype.Component;

@Component
public class InvitationValidator {
    public void validateRespond(InvitationEntity invitation,
                                 UserEntity receiver) {
        if(!invitation.getReceiver().getId().equals(receiver.getId())
                || !invitation.getStatus().equals(RequestStatus.PENDING)) {
            throw new AppException(ErrorCode.RESOURCE_NOT_FOUND);
        }
    }
}
