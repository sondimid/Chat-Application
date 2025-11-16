package com.example.server.repository;

import com.example.server.entity.InvitationEntity;
import com.example.server.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvitationRepository extends JpaRepository<InvitationEntity, Long> {
    Page<InvitationEntity> findAllByReceiver(UserEntity receiver, Pageable pageable);

    Page<InvitationEntity> findAllBySender(UserEntity sender, Pageable pageable);
}

