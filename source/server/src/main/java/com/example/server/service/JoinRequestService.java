package com.example.server.service;

import com.example.server.DTOs.request.CreateJoinRequestReq;
import com.example.server.DTOs.request.ResponseJoinRequestReq;
import com.example.server.DTOs.response.JoinRequestResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;



public interface JoinRequestService {
    JoinRequestResponse create(CreateJoinRequestReq createJoinRequestReq);
    JoinRequestResponse response(ResponseJoinRequestReq responseJoinRequestReq);
    Page<JoinRequestResponse> getAllBySender(Pageable pageable);
    Page<JoinRequestResponse> getAllByRoom(Long  roomId, Pageable pageable);
}
