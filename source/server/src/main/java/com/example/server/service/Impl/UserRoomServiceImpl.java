package com.example.server.service.Impl;

import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.entity.UserRoom;
import com.example.server.repository.UserRoomRepository;
import com.example.server.service.UserRoomService;
import com.example.server.service.factory.UserRoomFactory;
import com.example.server.service.provider.UserRoomProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserRoomServiceImpl implements UserRoomService {
    private final UserRoomRepository userRoomRepository;
    private final UserRoomProvider userRoomProvider;
    private final UserRoomFactory userRoomFactory;

    @Override
    public void leaveRoom(RoomEntity room, UserEntity user) {
        userRoomRepository.deleteByRoomAndUser(room, user);
    }

    @Override
    public void joinRoom(RoomEntity room, UserEntity user, RoleEntity role) {
        UserRoom userRoom = userRoomFactory.createUserRoom(room, user, role);
        userRoomRepository.save(userRoom);
    }
}
