package com.example.server.service.Impl;

import com.example.server.DTOs.request.CreateInvitationReq;
import com.example.server.DTOs.request.ResponseInvitationReq;
import com.example.server.DTOs.response.InvitationResponse;
import com.example.server.entity.InvitationEntity;
import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.Role;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.mapper.InvitationMapper;
import com.example.server.repository.InvitationRepository;
import com.example.server.service.InvitationService;
import com.example.server.service.factory.InvitationFactory;
import com.example.server.service.handler.ResponseInvitationHandler;
import com.example.server.service.provider.InvitationProvider;
import com.example.server.service.provider.RoleProvider;
import com.example.server.service.provider.RoomProvider;
import com.example.server.service.provider.UserProvider;
import com.example.server.service.validator.InvitationValidator;
import com.example.server.service.validator.RoomValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InvitationServiceImpl implements InvitationService {
    private final InvitationRepository invitationRepository;
    private final InvitationMapper invitationMapper;
    private final InvitationValidator invitationValidator;
    private final List<ResponseInvitationHandler> handlers;
    private final RoomProvider roomProvider;
    private final UserProvider userProvider;
    private final RoomValidator roomValidator;
    private final InvitationProvider invitationProvider;
    private final InvitationFactory invitationFactory;
    private final RoleProvider roleProvider;

    @Override
    public InvitationResponse invite(CreateInvitationReq createInvitationReq) {
        RoomEntity room = roomProvider.getById(createInvitationReq.getRoomId());
        UserEntity receiverEntity = userProvider.getById(createInvitationReq.getReceiverId());

        roomValidator.validateUserNotInRoom(room, createInvitationReq.getReceiverId());

        InvitationEntity invitationEntity = invitationFactory.create(
                userProvider.getByAuthentication(),
                receiverEntity,
                room);

        return invitationMapper.toResponse(invitationEntity);
    }

    @Override
    public InvitationResponse respond(ResponseInvitationReq responseInvitationReq) {
        InvitationEntity invitation = invitationProvider.getInvitationById(responseInvitationReq.getInvitationId());
        UserEntity receiver = userProvider.getByAuthentication();
        RoleEntity memberRole = roleProvider.getRoleByName(Role.MEMBER.name());

        invitationValidator.validateRespond(invitation, receiver);

        handlers.stream().filter(handle -> handle.canHandle(responseInvitationReq.getStatus()))
                .findFirst()
                .orElseThrow(() -> new AppException(ErrorCode.STATUS_NOT_FOUND))
                .handle(invitation, memberRole);

        return invitationMapper.toResponse(invitation);
    }

    @Override
    public Page<InvitationResponse> getAllInvitationsByReceiver(Pageable pageable) {
        UserEntity receiver = userProvider.getByAuthentication();
        return invitationRepository.findAllByReceiver(receiver, pageable)
                .map(invitationMapper::toResponse);
    }

    @Override
    public Page<InvitationResponse> getAllInvitationsBySender(Pageable pageable) {
        UserEntity sender = userProvider.getByAuthentication();
        return invitationRepository.findAllBySender(sender, pageable)
                .map(invitationMapper::toResponse);
    }
}
