package com.example.server.DTOs.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LastMessageResponse {
    private Long id;
    private String content;
    private Long senderId;
    private Long receiverId;
    private String senderName;
    private String senderAvatar;
}