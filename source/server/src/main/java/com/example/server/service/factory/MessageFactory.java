package com.example.server.service.factory;

import com.example.server.entity.MessageEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.enums.MessageType;
import org.springframework.stereotype.Component;

@Component
public class MessageFactory {
    public MessageEntity createMessage(UserEntity sender,
                                       UserEntity receiver,
                                       RoomEntity room,
                                       String content,
                                       MessageType type) {
        return MessageEntity.builder()
                .room(room)
                .sender(sender)
                .receiver(receiver)
                .content(content)
                .type(type)
                .build();
    }
}
