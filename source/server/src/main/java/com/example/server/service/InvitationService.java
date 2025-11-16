package com.example.server.service;

import com.example.server.DTOs.request.CreateInvitationReq;
import com.example.server.DTOs.request.ResponseInvitationReq;
import com.example.server.DTOs.response.InvitationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InvitationService {
    InvitationResponse invite(CreateInvitationReq createInvitationReq);
    InvitationResponse respond(ResponseInvitationReq responseInvitationReq);
    Page<InvitationResponse> getAllInvitationsByReceiver(Pageable pageable);
    Page<InvitationResponse> getAllInvitationsBySender(Pageable pageable);
}
