package com.example.server.controller;

import com.example.server.DTOs.request.CreateMessageReq;
import com.example.server.DTOs.request.CreateMessageRoomReq;
import com.example.server.DTOs.response.ResponseUtil;
import com.example.server.entity.UserEntity;
import com.example.server.enums.Message;
import com.example.server.service.MessageService;
import com.example.server.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/message")
public class MessageController {
    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;
    private final UserService userService;

    @MessageMapping("/room")
    public void sendToRoom(@Payload CreateMessageRoomReq req, Principal principal) {
        String destination = String.format("/topic/%s", req.getRoomId());
        messagingTemplate.convertAndSend(destination, req);
        messageService.createMessageRoom(req, principal);
    }

    @MessageMapping("/user")
    public void sendToUser(@Payload CreateMessageReq messageReq, Principal principal) {
        System.out.println(principal.getName());
        String username = userService.findUsernameById(messageReq.getReceiverId());

        messagingTemplate.convertAndSendToUser(username,"/queue/messages", messageReq);
        messageService.createMessage(messageReq, principal);
    }

    @GetMapping("/last/paging")
    public Object getLastMessagePaging(@RequestParam(name = "pageNum", defaultValue = "0") Integer pageNum,
                                       @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNum, pageSize, Sort.by("updatedAt").descending());

        return ResponseUtil
                .buildResponse(HttpStatus.OK, Message.GET_SUCCESS, messageService.getLastMessages(pageable));
    }

    @GetMapping("/keyword/paging")
    public Object findUser(@RequestParam(name = "keyword", defaultValue = "") String keyword,
                           @RequestParam(name = "page", defaultValue = "0") Integer page,
                           @RequestParam(name = "size", defaultValue = "10") Integer size) {Pageable pageable = PageRequest.of(page, size);
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                messageService.getByKeyword(keyword, pageable)
        );
    }

    @GetMapping("/user/{id}")
    public Object getAllMessageByUserId(@PathVariable(name = "id") Long id) {
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                messageService.getByUserId(id)
        );
    }

}