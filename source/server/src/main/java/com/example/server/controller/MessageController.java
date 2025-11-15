package com.example.server.controller;

import com.example.server.DTOs.request.CreateMessageReq;
import com.example.server.entity.UserEntity;
import com.example.server.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/message")
public class MessageController {
    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/room")
    public void sendToRoom(@Payload CreateMessageReq messageReq, Principal principal) {
        String destination = String.format("/topic/%s", messageReq.getRoomId());
        messagingTemplate.convertAndSend(destination, messageReq);
        messageService.createMessage(messageReq, principal);
    }
}
