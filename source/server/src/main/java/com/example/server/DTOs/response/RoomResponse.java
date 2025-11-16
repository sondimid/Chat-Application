package com.example.server.DTOs.response;

import lombok.*;

import java.util.List;
import java.util.Set;

@Data
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoomResponse {
    private Long id;
    private String name;
    private List<MessageResponse> messages;
}
