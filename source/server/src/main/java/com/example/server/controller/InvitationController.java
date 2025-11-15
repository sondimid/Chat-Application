package com.example.server.controller;

import com.example.server.DTOs.request.CreateInvitationReq;
import com.example.server.DTOs.request.ResponseInvitationReq;
import com.example.server.DTOs.response.ResponseUtil;
import com.example.server.enums.Message;
import com.example.server.service.InvitationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/invitation")
@RequiredArgsConstructor
public class InvitationController {
    private final InvitationService invitationService;

    @PreAuthorize("@roomSecurity.isRoomMember(authentication, #createInvitationReq.roomId)")
    @PostMapping("/invite")
    public Object invite(@RequestBody CreateInvitationReq createInvitationReq) {
        return ResponseUtil.buildResponse(HttpStatus.ACCEPTED, Message.INVITE_SUCCESS,
                invitationService.invite(createInvitationReq));
    }

    @PostMapping("/respond")
    public Object respond(@RequestBody ResponseInvitationReq responseInvitationReq) {
        return ResponseUtil.buildResponse(HttpStatus.ACCEPTED, Message.RESPONSE_SUCCESS,
                invitationService.respond(responseInvitationReq));
    }

    @GetMapping("/user/receiver/all")
    public Object getAllInvitesSender(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                      @RequestParam(name = "size", defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC);
        return ResponseUtil.buildResponse(HttpStatus.OK, Message.GET_SUCCESS,
                invitationService.getAllInvitationsByReceiver(pageable));
    }

    @GetMapping("/user/sender/all")
    public Object getAllInvitesBySender(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                        @RequestParam(name = "size", defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC);
        return ResponseUtil.buildResponse(HttpStatus.OK, Message.GET_SUCCESS,
                invitationService.getAllInvitationsBySender(pageable));
    }

}
