package com.example.server.repository;

import com.example.server.entity.RoleEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.entity.UserRoom;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRoomRepository extends JpaRepository<UserRoom, Long> {
    boolean existsByRoomAndUser(RoomEntity room, UserEntity member);

    boolean existsByRoomAndUser_IdAndRole(RoomEntity room, Long id, RoleEntity role);

    List<UserRoom> findByRoom(RoomEntity room);

    void deleteByRoomAndUser(RoomEntity room, UserEntity user);

    Page<UserRoom> findByUser(UserEntity user, Pageable pageable);

    boolean existsByRoom_IdAndUser(Long roomId, UserEntity user);
}
