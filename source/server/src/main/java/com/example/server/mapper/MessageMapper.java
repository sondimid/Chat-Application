package com.example.server.mapper;

import com.example.server.DTOs.response.MessageResponse;
import com.example.server.entity.MessageEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MessageMapper {

    @Mapping(target = "senderId", source = "sender.id")
    @Mapping(target = "receiverId", source = "receiver.id")
    @Mapping(target = "roomId", source = "room.id")
    MessageResponse toMessageResponse(MessageEntity message);
}
