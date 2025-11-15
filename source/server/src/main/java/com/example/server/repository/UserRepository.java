package com.example.server.repository;

import com.example.server.entity.UserEntity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.Set;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);

    @Query("SELECT u FROM UserEntity u JOIN FETCH u.roles r JOIN FETCH r.permissions WHERE u.username = :username")
    Optional<UserEntity> findByUsernameWithRolesAndPermissions(@Param("username") String username);

    boolean existsByUsername(@NotBlank @Min(value = 6, message = "Username is too short") String username);

    Set<UserEntity> findByIdIn(@Size(min = 2, message = "Room must have at least 3 users") Set<Long> userIds);
}
