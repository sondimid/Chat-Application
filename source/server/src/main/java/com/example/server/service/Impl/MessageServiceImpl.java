package com.example.server.service.Impl;

import com.example.server.DTOs.request.CreateMessageReq;
import com.example.server.DTOs.request.CreateMessageRoomReq;
import com.example.server.DTOs.response.LastMessageResponse;
import com.example.server.DTOs.response.MessageResponse;
import com.example.server.entity.MessageEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.MessageType;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.mapper.MessageMapper;
import com.example.server.mapper.UserMapper;
import com.example.server.repository.MessageRepository;
import com.example.server.repository.UserRepository;
import com.example.server.service.MessageService;
import com.example.server.service.factory.MessageFactory;
import com.example.server.service.provider.RoomProvider;
import com.example.server.service.provider.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {
    private final MessageRepository messageRepository;
    private final RoomProvider roomProvider;
    private final UserProvider userProvider;
    private final MessageFactory messageFactory;
    private final MessageMapper messageMapper;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public MessageResponse createMessage(CreateMessageReq messageReq,
                                         Principal senderPrincipal) {
        UserEntity sender = userRepository.findByUsername(senderPrincipal.getName())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        UserEntity receiver = userRepository.findById(messageReq.getReceiverId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        MessageEntity message = MessageEntity.builder()
                .sender(sender)
                .receiver(receiver)
                .content(messageReq.getContent())
                .room(null)
                .type(MessageType.DIRECT)
                .build();

        return messageMapper.toMessageResponse(messageRepository.save(message));
    }

    @Override
    public Page<LastMessageResponse> getLastMessages(Pageable pageable) {
        UserEntity user = userProvider.getByAuthentication();
        return messageRepository.findAllBySenderOrReceiver(user, user, pageable).map(messageMapper::toLastMessageResponse);
    }

    @Override
    public Page<LastMessageResponse> getByKeyword(String keyword, Pageable pageable) {
        UserEntity user = userProvider.getByAuthentication();

        return userRepository.findAllByUsernameContain(keyword,user, pageable).map(userMapper::toLastMessageResponse);

    }

    @Override
    public List<MessageResponse> getByUserId(Long id) {
        UserEntity user = userProvider.getByAuthentication();
        UserEntity user1 = userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        return messageRepository.findBetweenUsers(user, user1).stream().map(messageMapper::toMessageResponse).toList();
    }

    @Override
    public void createMessageRoom(CreateMessageRoomReq req, Principal principal) {
        UserEntity sender = userProvider.getById(req.getSenderId());
        RoomEntity room = roomProvider.getById(req.getRoomId());
        MessageEntity message = messageFactory
                .createMessage(sender, null, room, req.getContent(), MessageType.ROOM);
        messageRepository.save(message);
    }
}
