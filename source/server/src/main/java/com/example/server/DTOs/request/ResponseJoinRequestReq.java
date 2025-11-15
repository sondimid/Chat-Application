package com.example.server.DTOs.request;

import com.example.server.enums.RequestStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseJoinRequestReq {
    private Long id;
    
    private RequestStatus status;
}
