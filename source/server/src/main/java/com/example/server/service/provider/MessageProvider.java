package com.example.server.service.provider;

import com.example.server.DTOs.response.MessageResponse;
import com.example.server.entity.MessageEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.mapper.MessageMapper;
import com.example.server.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageProvider {
    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;

    public MessageResponse getLastMessage(RoomEntity room) {
        MessageEntity message = messageRepository.findTopByRoomOrderByCreatedAtDesc(room);
        return messageMapper.toMessageResponse(message);
    }
}
