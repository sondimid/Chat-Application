package com.example.server.service.validator;

import com.example.server.DTOs.request.ResponseJoinRequestReq;
import com.example.server.enums.RequestStatus;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import org.springframework.stereotype.Component;

@Component
public class JoinRequestValidator {
    public void validateResponse(ResponseJoinRequestReq responseJoinRequestReq) {
        if(!RequestStatus.PENDING.equals(responseJoinRequestReq.getStatus())) {
            throw new AppException(ErrorCode.RESOURCE_NOT_FOUND);
        }
    }
}
