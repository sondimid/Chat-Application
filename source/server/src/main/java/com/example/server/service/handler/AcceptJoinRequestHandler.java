package com.example.server.service.handler;

import com.example.server.DTOs.request.ResponseJoinRequestReq;
import com.example.server.entity.*;
import com.example.server.enums.RequestStatus;
import com.example.server.service.UserRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AcceptJoinRequestHandler implements ResponseJoinRequestHandler {
    private final UserRoomService userRoomService;
    @Override
    public boolean canHandle(ResponseJoinRequestReq responseJoinRequestReq) {
        return RequestStatus.ACCEPTED.equals(responseJoinRequestReq.getStatus());
    }

    @Override
    public void handle(JoinRequestEntity joinRequestEntity, RoleEntity memberRole) {
        joinRequestEntity.setStatus(RequestStatus.ACCEPTED);
        UserEntity requester = joinRequestEntity.getSender();
        RoomEntity room = joinRequestEntity.getRoom();
        userRoomService.joinRoom(room, requester, memberRole);
    }


}
