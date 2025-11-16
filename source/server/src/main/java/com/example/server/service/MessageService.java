package com.example.server.service;

import com.example.server.DTOs.request.CreateMessageReq;
import com.example.server.DTOs.request.CreateMessageRoomReq;
import com.example.server.DTOs.response.LastMessageResponse;
import com.example.server.DTOs.response.MessageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.security.Principal;
import java.util.List;

public interface MessageService {
    MessageResponse createMessage(CreateMessageReq messageReq,
                                  Principal sender);

    Page<LastMessageResponse> getLastMessages(Pageable pageable);

    Page<LastMessageResponse> getByKeyword(String keyword, Pageable pageable);

    List<MessageResponse> getByUserId(Long id);

    void createMessageRoom(CreateMessageRoomReq req, Principal principal);
}
