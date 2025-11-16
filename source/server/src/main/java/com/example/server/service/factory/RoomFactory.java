package com.example.server.service.factory;

import com.example.server.DTOs.request.CreateRoomReq;
import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.entity.UserRoom;
import com.example.server.repository.RoomRepository;
import com.example.server.repository.UserRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RoomFactory {
    private final UserRoomRepository userRoomRepository;
    private final RoomRepository roomRepository;

    public RoomEntity createRoom(CreateRoomReq createRoomReq,
                                 Set<UserEntity> members,
                                 UserEntity owner,
                                 RoleEntity memberRole,
                                 RoleEntity ownerRole) {

        RoomEntity roomEntity = RoomEntity.builder()
                .name(createRoomReq.getName())
                .owner(owner)
                .build();
        roomRepository.save(roomEntity);

        Set<UserRoom> userRooms = members.stream().map(user -> UserRoom.builder()
                .user(user)
                .nickName(user.getUsername())
                .room(roomEntity)
                .role(memberRole)
                .build()).collect(Collectors.toSet());

        UserRoom userRoom = UserRoom.builder()
                .role(ownerRole)
                .room(roomEntity)
                .nickName(owner.getUsername())
                .user(owner)
                .build();

        userRooms.add(userRoom);

        userRoomRepository.saveAll(userRooms);

        return roomEntity;
    }
}
