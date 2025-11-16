package com.example.server.service;

import com.example.server.DTOs.request.CreateRoomReq;
import com.example.server.DTOs.response.RoomResponse;
import com.example.server.DTOs.response.SummaryRoomResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RoomService {
    RoomResponse createRoom(CreateRoomReq createRoomReq);

    RoomResponse removeUser(Long  groupId, Long  userId);

    void leaveRoom(Long  roomId);

    Page<SummaryRoomResponse> getAllRoomsByMember(Pageable pageable);

    List<SummaryRoomResponse> getAllRoomByKeyword(String keyword);

    RoomResponse getMessageByRoom(Long id);
}
