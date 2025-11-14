package com.example.server.Controller;

import com.example.server.DTOs.Request.CreateMessageReq;
import com.example.server.Entity.UserEntity;
import com.example.server.Service.MessageService;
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
