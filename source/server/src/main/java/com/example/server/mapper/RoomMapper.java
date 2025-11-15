package com.example.server.mapper;

import com.example.server.DTOs.request.CreateRoomReq;
import com.example.server.DTOs.response.RoomResponse;
import com.example.server.DTOs.response.SummaryRoomResponse;
import com.example.server.entity.RoomEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    RoomEntity toRoomEntity(CreateRoomReq createRoomReq);

    RoomResponse toRoomResponse(RoomEntity roomEntity);

    SummaryRoomResponse toSummaryRoomResponse(RoomEntity roomEntity);
}
