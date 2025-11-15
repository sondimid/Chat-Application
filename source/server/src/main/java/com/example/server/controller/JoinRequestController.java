package com.example.server.controller;

import com.example.server.DTOs.request.CreateJoinRequestReq;
import com.example.server.DTOs.request.ResponseJoinRequestReq;
import com.example.server.DTOs.response.ResponseUtil;
import com.example.server.enums.Message;
import com.example.server.service.JoinRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/join-request")
@RequiredArgsConstructor
public class JoinRequestController {
    private final JoinRequestService joinRequestService;

    @PostMapping("/request")
    public Object joinRequest(@RequestBody CreateJoinRequestReq createJoinRequestReq) {
        return ResponseUtil.buildResponse(
                HttpStatus.CREATED,
                Message.CREATE_SUCCESS,
                joinRequestService.create(createJoinRequestReq)
        );
    }

    @PreAuthorize("hasAuthority(@roomSecurity.isRoomOwnerByJoinRequest(authentication, #responseJoinRequestReq.id))")
    @PostMapping("/respond")
    public Object responseRequest(@RequestBody ResponseJoinRequestReq responseJoinRequestReq) {
        return ResponseUtil.buildResponse(HttpStatus.ACCEPTED,
                Message.RESPONSE_SUCCESS,
                joinRequestService.response(responseJoinRequestReq)
        );
    }

    @GetMapping("/user/sender/all")
    public Object getAllRequests(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                 @RequestParam(name = "size", defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC);
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                joinRequestService.getAllBySender(pageable)
        );
    }

    @PreAuthorize("hasAuthority(@roomSecurity.isRoomOwner(authentication, #idRoom))")
    @GetMapping("/user/{idRoom}/all")
    public Object getAllRequestsByRoom(@PathVariable Long idRoom,
                                       @RequestParam(name = "page", defaultValue = "0") Integer page,
                                       @RequestParam(name = "size", defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC);
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                joinRequestService.getAllByRoom(idRoom, pageable)
        );
    }
}
