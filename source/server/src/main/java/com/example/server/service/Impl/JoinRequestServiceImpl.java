package com.example.server.service.Impl;

import com.example.server.DTOs.request.CreateJoinRequestReq;
import com.example.server.DTOs.request.ResponseJoinRequestReq;
import com.example.server.DTOs.response.JoinRequestResponse;
import com.example.server.entity.JoinRequestEntity;
import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.Role;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.mapper.JoinRequestMapper;
import com.example.server.repository.JoinRequestRepository;
import com.example.server.service.JoinRequestService;
import com.example.server.service.factory.JoinRequestFactory;
import com.example.server.service.handler.ResponseJoinRequestHandler;
import com.example.server.service.provider.RoleProvider;
import com.example.server.service.provider.RoomProvider;
import com.example.server.service.provider.UserProvider;
import com.example.server.service.validator.JoinRequestValidator;
import com.example.server.service.validator.RoomValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JoinRequestServiceImpl implements JoinRequestService {
    private final JoinRequestRepository joinRequestRepository;
    private final JoinRequestMapper joinRequestMapper;
    private final UserProvider userProvider;
    private final RoomProvider roomProvider;
    private final RoomValidator roomValidator;
    private final JoinRequestFactory joinRequestFactory;
    private final List<ResponseJoinRequestHandler> handlers;
    private final RoleProvider roleProvider;
    private final JoinRequestValidator joinRequestValidator;

    @Override
    public JoinRequestResponse create(CreateJoinRequestReq createJoinRequestReq) {
        UserEntity requester = userProvider.getByAuthentication();
        RoomEntity room = roomProvider.getById(createJoinRequestReq.getRoomId());

        roomValidator.validateUserNotInRoom(room, requester.getId());

        return joinRequestMapper
                .toResponse(joinRequestRepository.save(joinRequestFactory.create(requester, room)));
    }

    @Override
    public JoinRequestResponse response(ResponseJoinRequestReq responseJoinRequestReq) {
        JoinRequestEntity joinRequestEntity = joinRequestRepository.findById(responseJoinRequestReq.getId()).get();
        RoleEntity memberRole = roleProvider.getRoleByName(Role.MEMBER.name());

        joinRequestValidator.validateResponse(responseJoinRequestReq);

        handlers.stream().filter(handler -> handler.canHandle(responseJoinRequestReq))
                .findFirst()
                .orElseThrow(() -> new AppException(ErrorCode.STATUS_NOT_FOUND))
                .handle(joinRequestEntity, memberRole);

        return joinRequestMapper.toResponse(joinRequestRepository.save(joinRequestEntity));
    }

    @Override
    public Page<JoinRequestResponse> getAllBySender(Pageable pageable) {
        UserEntity sender = userProvider.getByAuthentication();
        return joinRequestRepository.findAllBySender(sender, pageable)
                .map(joinRequestMapper::toResponse);
    }

    @Override
    public Page<JoinRequestResponse> getAllByRoom(Long roomId, Pageable pageable) {
        RoomEntity room = roomProvider.getById(roomId);
        return joinRequestRepository.findAllByRoom(room, pageable)
                .map(joinRequestMapper::toResponse);
    }
}
