package com.example.server.service.factory;

import com.example.server.entity.JoinRequestEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.RequestStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JoinRequestFactory {

    public JoinRequestEntity create(UserEntity requester, RoomEntity room) {
        return JoinRequestEntity.builder()
                .sender(requester)
                .room(room)
                .status(RequestStatus.PENDING)
                .build();
    }
}
