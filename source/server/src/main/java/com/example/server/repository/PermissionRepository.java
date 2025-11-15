package com.example.server.repository;

import com.example.server.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface PermissionRepository extends JpaRepository<PermissionEntity, Long> {
    Set<PermissionEntity> findAllByNameIn(List<String> string);
}
