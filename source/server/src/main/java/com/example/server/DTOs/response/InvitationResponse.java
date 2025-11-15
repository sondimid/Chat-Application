package com.example.server.DTOs.response;

import com.example.server.enums.RequestStatus;
import lombok.Data;

@Data
public class InvitationResponse {
    private Long id;
    private Long receiverId;
    private Long senderId;
    private Long roomId;
    private RequestStatus status;
}
