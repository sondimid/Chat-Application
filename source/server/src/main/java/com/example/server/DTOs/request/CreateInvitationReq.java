package com.example.server.DTOs.request;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateInvitationReq {
    private Long roomId;
    private Long receiverId;
}
