package com.example.server.repository;

import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.entity.UserRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity, Long> {
    boolean existsByIdAndOwner_Id(Long roomId, Long id);


    List<RoomEntity> findByNameContainingIgnoreCase(String keyword);
}

