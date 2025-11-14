package com.example.server.DTOs.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateRoomReq {
    private String name;

    @Size(min = 2, message = "Room must have at least 3 users")
    private Set<Long> userIds;
}
