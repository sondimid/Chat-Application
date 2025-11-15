package com.example.server.repository;

import com.example.server.entity.JoinRequestEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface JoinRequestRepository extends JpaRepository<JoinRequestEntity, Long> {
    Page<JoinRequestEntity> findAllBySender(UserEntity sender, Pageable pageable);

    Page<JoinRequestEntity> findAllByRoom(RoomEntity room, Pageable pageable);
}
