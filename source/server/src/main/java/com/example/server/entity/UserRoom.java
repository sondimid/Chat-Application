package com.example.server.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_room")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRoom extends BaseEntity{
    @Column(name = "nick_name")
    private String nickName;

    @ManyToOne(fetch = FetchType.LAZY)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    private RoomEntity room;

    @ManyToOne(fetch = FetchType.LAZY)
    private RoleEntity role;
}
