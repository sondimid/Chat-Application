package com.example.server.DTOs.response;

import com.example.server.enums.RequestStatus;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class JoinRequestResponse {
    private Long id;

    private Long senderId;

    private Long roomId;

    private RequestStatus status;
}
