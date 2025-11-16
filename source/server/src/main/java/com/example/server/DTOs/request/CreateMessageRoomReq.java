package com.example.server.DTOs.request;

import lombok.Data;

@Data
public class CreateMessageRoomReq {
    private Long roomId;
    private Long senderId;
    private String senderName;
    private String senderAvatar;
    private String content;
}