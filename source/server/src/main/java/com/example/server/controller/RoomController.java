package com.example.server.controller;

import com.example.server.DTOs.request.CreateRoomReq;
import com.example.server.DTOs.response.ResponseUtil;
import com.example.server.enums.Message;
import com.example.server.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/room")
public class RoomController {
    private final RoomService roomService;

    @PostMapping
    public Object createRoom(@RequestBody CreateRoomReq createRoomReq) {
        return ResponseUtil.buildResponse(HttpStatus.CREATED,
                Message.CREATE_SUCCESS, roomService.createRoom(createRoomReq));
    }

    @PreAuthorize("@roomSecurity.isRoomOwner(authentication, #roomId)")
    @DeleteMapping("/{roomId}/member/{userId}")
    public Object deleteMember(@PathVariable Long  roomId, @PathVariable Long  userId) {
        return ResponseUtil.buildResponse(
                HttpStatus.ACCEPTED,
                Message.REMOVE_USER_SUCCESS,
                roomService.removeUser(roomId, userId)
        );
    }

    @PreAuthorize("@roomSecurity.isRoomMember(authentication, #roomId)")
    @DeleteMapping("/{roomId}/member")
    public Object leaveRoom(@PathVariable Long  roomId) {
        roomService.leaveRoom(roomId);
        return ResponseUtil.buildResponse(
                HttpStatus.ACCEPTED,
                Message.LEAVE_SUCCESS,
                Message.LEAVE_SUCCESS
        );
    }

    @GetMapping("/member/all")
    public Object getAllRoomsByMember(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                      @RequestParam(name = "size", defaultValue = "10") Integer size) {

        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC);
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                roomService.getAllRoomsByMember(pageable)
        );
    }

    @GetMapping("/{keyword}")
    public Object getRoomByKeyword(@PathVariable String keyword) {
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                roomService.getAllRoomByKeyword(keyword)
        );
    }

    @GetMapping("/message/{id}")
    public Object getMessageByRoom(@PathVariable Long id) {
        return ResponseUtil.buildResponse(
                HttpStatus.OK,
                Message.GET_SUCCESS,
                roomService.getMessageByRoom(id)
        );
    }

}
