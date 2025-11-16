package com.example.server.service.factory;

import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.entity.UserRoom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserRoomFactory {
    public UserRoom createUserRoom(RoomEntity roomEntity,
                                   UserEntity userEntity,
                                   RoleEntity memberRole) {
        return UserRoom.builder()
                .room(roomEntity)
                .user(userEntity)
                .role(memberRole)
                .nickName(userEntity.getUsername())
                .build();
    }
}
