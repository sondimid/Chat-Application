package com.example.server.repository;

import com.example.server.DTOs.response.MessageResponse;
import com.example.server.entity.MessageEntity;
import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {
    MessageEntity findTopByRoomOrderByCreatedAtDesc(RoomEntity room);

    //    @Query("select m from MessageEntity m where ")
    Page<MessageEntity> findAllBySenderOrReceiver(@Param("sender") UserEntity sender,
                                                  @Param("receiver") UserEntity receiver,
                                                  Pageable pageable);

    //    List<MessageEntity> findAllByContentContainingOrRoom_NameContainingOr
    @Query("select m from MessageEntity m where m.sender <> :user" +
            " and ( m.content like CONCAT('%',:keyword,'%') or m.sender.username like CONCAT('%',:keyword,'%')) ")
    Page<MessageEntity> findByKeyword(@Param("user") UserEntity user,
                                      @Param("keyword") String keyword,
                                      Pageable pageable);

    @Query("select m from MessageEntity m where (m.sender = :user and m.receiver = :user1) or" +
            " (m.sender = :user1 and m.receiver = :user) order by m.createdAt ASC")
    List<MessageEntity> findBetweenUsers(@Param("user") UserEntity user,
                                         @Param("user1") UserEntity user1);

    @Query("select m from MessageEntity m where m.room.id = :id order by m.createdAt ASC")
    List<MessageEntity> findAllByRoom_Id(Long id);
}
