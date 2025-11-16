package com.example.server.service.handler;

import com.example.server.entity.*;
import com.example.server.enums.RequestStatus;
import com.example.server.service.UserRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AcceptInvitationHandler implements ResponseInvitationHandler {
    private final UserRoomService userRoomService;

    @Override
    public boolean canHandle(RequestStatus status) {
        return status == RequestStatus.ACCEPTED;
    }

    @Override
    public void handle(InvitationEntity invitation, RoleEntity memberRole) {
        invitation.setStatus(RequestStatus.ACCEPTED);
        UserEntity receiver = invitation.getReceiver();

        RoomEntity room = invitation.getRoom();

        userRoomService.joinRoom(room, receiver, memberRole);
    }
}
