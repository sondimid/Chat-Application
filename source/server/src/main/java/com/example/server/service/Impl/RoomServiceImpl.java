package com.example.server.service.Impl;

import com.example.server.DTOs.request.CreateRoomReq;
import com.example.server.DTOs.response.MessageResponse;
import com.example.server.DTOs.response.RoomResponse;
import com.example.server.DTOs.response.SummaryRoomResponse;
import com.example.server.entity.*;
import com.example.server.enums.Role;
import com.example.server.mapper.MessageMapper;
import com.example.server.mapper.RoomMapper;
import com.example.server.repository.MessageRepository;
import com.example.server.repository.RoomRepository;
import com.example.server.service.RoomService;
import com.example.server.service.UserRoomService;
import com.example.server.service.factory.RoomFactory;
import com.example.server.service.provider.*;
import com.example.server.service.validator.RoomValidator;
import com.example.server.service.validator.UserValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;
    private final UserValidator userValidator;
    private final RoomFactory roomFactory;
    private final RoomValidator roomValidator;
    private final UserProvider userProvider;
    private final RoomProvider roomProvider;
    private final RoleProvider roleProvider;
    private final UserRoomService userRoomService;
    private final UserRoomProvider userRoomProvider;
    private final MessageProvider messageProvider;
    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;

    @Override
    public RoomResponse createRoom(CreateRoomReq createRoomReq) {
        Set<UserEntity> userEntities = userProvider.getUsers(createRoomReq.getUserIds());
        RoleEntity memberRole = roleProvider.getRoleByName(Role.MEMBER.name());
        RoleEntity ownerRole = roleProvider.getRoleByName(Role.OWNER.name());
        UserEntity owner = userProvider.getByAuthentication();

       RoomEntity roomEntity = roomFactory.createRoom(createRoomReq,
               userEntities,
               owner,
               memberRole,
               ownerRole);
        return roomMapper.toRoomResponse(roomEntity);
    }

    @Override
    public RoomResponse removeUser(Long groupId, Long userId) {
        RoomEntity roomEntity = roomProvider.getById(groupId);
        UserEntity user = userProvider.getById(userId);

        roomValidator.validateUserInRoom(roomEntity, userId);

        userRoomService.leaveRoom(roomEntity, user);
        return roomMapper.toRoomResponse(roomEntity);
    }

    @Override
    public void leaveRoom(Long roomId) {
        RoomEntity roomEntity = roomProvider.getById(roomId);
        UserEntity userEntity = userProvider.getByAuthentication();

        userRoomService.leaveRoom(roomEntity, userEntity);
    }

    @Override
    public Page<SummaryRoomResponse> getAllRoomsByMember(Pageable pageable) {
        Page<UserRoom> userRoomPage = userRoomProvider.getByUser(pageable);

        return userRoomPage.map(userRoom -> {
                    RoomEntity roomEntity = userRoom.getRoom();
                    SummaryRoomResponse summaryRoomResponse = roomMapper.toSummaryRoomResponse(roomEntity);
                    summaryRoomResponse.setLastMessage(messageProvider.getLastMessage(roomEntity));
                    return summaryRoomResponse;
                });
    }

    @Override
    public List<SummaryRoomResponse> getAllRoomByKeyword(String keyword) {
        return roomRepository.findByNameContainingIgnoreCase(keyword)
                .stream().map(roomMapper::toSummaryRoomResponse).toList();
    }

    @Override
    public RoomResponse getMessageByRoom(Long id) {
        List<MessageEntity> messageEntities = messageRepository.findAllByRoom_Id(id);
        List<MessageResponse> messageResponses =  messageEntities.stream().map(messageMapper::toMessageResponse).toList();
        RoomResponse roomResponse = RoomResponse.builder()
                .messages(messageResponses)
                .id(id)
                .name(roomProvider.getById(id).getName())
                .build();
        return roomResponse;

    }

}
