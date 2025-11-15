package com.example.server.DTOs.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateJoinRequestReq {
    private Long roomId;
}
