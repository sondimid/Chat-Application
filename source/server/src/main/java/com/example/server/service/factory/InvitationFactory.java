package com.example.server.service.factory;

import com.example.server.entity.InvitationEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.RequestStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InvitationFactory {
    public InvitationEntity create(UserEntity sender, UserEntity receiver, RoomEntity room) {
        return InvitationEntity.builder()
                .sender(sender)
                .receiver(receiver)
                .room(room)
                .status(RequestStatus.PENDING)
                .build();
    }
}
