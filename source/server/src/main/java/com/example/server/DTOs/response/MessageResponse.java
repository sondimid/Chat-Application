package com.example.server.DTOs.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MessageResponse {
    private Long id;
    private String content;
    private Long senderId;
    private Long receiverId;
    private Long roomId;
}
