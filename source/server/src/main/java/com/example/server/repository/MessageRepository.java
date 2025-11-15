package com.example.server.repository;

import com.example.server.DTOs.response.MessageResponse;
import com.example.server.entity.MessageEntity;
import com.example.server.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {
    MessageEntity findTopByRoomOrderByCreatedAtDesc(RoomEntity room);
}
