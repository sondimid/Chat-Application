package com.example.server.DTOs.request;

import com.example.server.enums.RequestStatus;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseInvitationReq {
    private Long invitationId;

    private RequestStatus status;
}
