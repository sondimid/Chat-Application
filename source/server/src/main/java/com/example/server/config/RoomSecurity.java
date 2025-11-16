package com.example.server.config;

import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.Role;
import com.example.server.repository.JoinRequestRepository;
import com.example.server.repository.RoomRepository;
import com.example.server.repository.UserRoomRepository;
import com.example.server.service.provider.JoinRequestProvider;
import com.example.server.service.provider.RoleProvider;
import com.example.server.service.provider.RoomProvider;

import com.example.server.service.provider.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Slf4j
@Component("roomSecurity")
@RequiredArgsConstructor

public class RoomSecurity {
    private final UserRoomRepository userRoomRepository;
    private final RoomProvider roomProvider;
    private final JoinRequestProvider joinRequestProvider;
    private final RoomRepository roomRepository;
    private final RoleProvider roleProvider;

    public boolean isRoomOwner(Authentication authentication,Long roomId) {
        UserEntity owner = (UserEntity) authentication.getPrincipal();
        return roomRepository.existsByIdAndOwner_Id(roomId, owner.getId());
    }

    public boolean isRoomMember(Authentication authentication, Long roomId) {
        UserEntity user = (UserEntity) authentication.getPrincipal();
        RoomEntity room = roomProvider.getById(roomId);

        RoleEntity memberRole = roleProvider.getRoleByName(Role.MEMBER.name());
        RoleEntity ownerRole = roleProvider.getRoleByName(Role.OWNER.name());

        return userRoomRepository.existsByRoomAndUser_IdAndRole(room, user.getId(), memberRole)
                || userRoomRepository.existsByRoomAndUser_IdAndRole(room, user.getId(), ownerRole);
    }

    public boolean isRoomOwnerByJoinRequest(Authentication authentication, Long  joinRequestId) {
        UserEntity owner = (UserEntity) authentication.getPrincipal();
        return joinRequestProvider.getById(joinRequestId)
                .getRoom().getOwner().getId().equals(owner.getId());
    }
}
