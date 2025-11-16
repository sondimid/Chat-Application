package com.example.server.service.handler;

import com.example.server.entity.InvitationEntity;
import com.example.server.entity.RoleEntity;
import com.example.server.enums.RequestStatus;

public class DeclineInvitationHandler implements ResponseInvitationHandler {
    @Override
    public boolean canHandle(RequestStatus status) {
        return status == RequestStatus.DECLINED;
    }

    @Override
    public void handle(InvitationEntity invitation, RoleEntity role) {
        invitation.setStatus(RequestStatus.DECLINED);
    }
}
