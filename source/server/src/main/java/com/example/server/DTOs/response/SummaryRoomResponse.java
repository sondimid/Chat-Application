package com.example.server.DTOs.response;

import lombok.Data;

@Data
public class SummaryRoomResponse {
    private Long id;
    private String name;
    private MessageResponse lastMessage;
}
