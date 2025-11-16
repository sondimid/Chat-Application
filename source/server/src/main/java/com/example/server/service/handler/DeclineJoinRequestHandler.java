package com.example.server.service.handler;

import com.example.server.DTOs.request.ResponseJoinRequestReq;
import com.example.server.entity.JoinRequestEntity;
import com.example.server.entity.RoleEntity;
import com.example.server.enums.RequestStatus;

public class DeclineJoinRequestHandler implements ResponseJoinRequestHandler {
    @Override
    public boolean canHandle(ResponseJoinRequestReq responseJoinRequestReq) {
        return RequestStatus.DECLINED.equals(responseJoinRequestReq.getStatus());
    }

    @Override
    public void handle(JoinRequestEntity joinRequestEntity, RoleEntity memberRole) {
        joinRequestEntity.setStatus(RequestStatus.DECLINED);
    }
}
