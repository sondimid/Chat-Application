package com.example.server.mapper;

import com.example.server.DTOs.response.JoinRequestResponse;
import com.example.server.entity.JoinRequestEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface JoinRequestMapper {

    @Mapping(target = "roomId", source = "room.id")
    @Mapping(target = "senderId", source = "sender.id")
    JoinRequestResponse toResponse(JoinRequestEntity joinRequestEntity);

    List<JoinRequestResponse> toJoinRequestList(List<JoinRequestEntity> joinRequestEntities);
}
