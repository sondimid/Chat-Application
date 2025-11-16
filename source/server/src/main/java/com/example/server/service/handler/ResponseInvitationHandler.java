package com.example.server.service.handler;

import com.example.server.entity.InvitationEntity;
import com.example.server.entity.RoleEntity;
import com.example.server.enums.RequestStatus;

public interface ResponseInvitationHandler {
    boolean canHandle(RequestStatus status);

    void handle(InvitationEntity invitation,
                RoleEntity memberRole);
}
