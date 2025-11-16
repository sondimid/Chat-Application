package com.example.server.service;

import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;

public interface UserRoomService {
    void leaveRoom(RoomEntity room, UserEntity user);

    void joinRoom(RoomEntity room, UserEntity user, RoleEntity role);
}
