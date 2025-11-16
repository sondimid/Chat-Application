package com.example.server.service.handler;

import com.example.server.DTOs.request.ResponseJoinRequestReq;
import com.example.server.entity.JoinRequestEntity;
import com.example.server.entity.RoleEntity;

public interface ResponseJoinRequestHandler {
    boolean canHandle(ResponseJoinRequestReq responseJoinRequestReq);

    void handle(JoinRequestEntity joinRequestEntity,
                RoleEntity memberRole);
}
