package com.example.server.Entity;

import com.example.server.Enums.RequestStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "join_requests")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JoinRequestEntity extends BaseEntity {
    @ManyToOne(cascade = CascadeType.ALL)
    private UserEntity sender;

    @ManyToOne(cascade = CascadeType.ALL)
    private RoomEntity room;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;
}
