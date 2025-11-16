package com.example.server.mapper;

import com.example.server.DTOs.response.InvitationResponse;
import com.example.server.entity.InvitationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InvitationMapper {
    @Mapping(target = "receiverId", source = "receiver.id")
    @Mapping(target = "roomId", source = "room.id")
    @Mapping(target = "senderId", source = "sender.id")
    InvitationResponse toResponse(InvitationEntity invitationEntity);

    List<InvitationResponse> toResponseList(List<InvitationEntity> invitationEntities);
}

