package com.example.server.controller;

import com.example.server.DTOs.response.ResponseUtil;
import com.example.server.enums.Message;
import com.example.server.service.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/admin")
public class AdminController {
    private final AdminUserService adminUserService;

    @PutMapping("/{id}/lock")
    ResponseEntity<?> lock(@PathVariable Long  id) {
        adminUserService.lockUser(id);
        return ResponseUtil.buildResponse(
                HttpStatus.ACCEPTED,
                Message.LOCK_USER_SUCCESS,
                null
        );
    }

    @PutMapping("/{id}/unlock")
    ResponseEntity<?> unlock(@PathVariable Long  id) {
        adminUserService.unlockUser(id);
        return ResponseUtil.buildResponse(
                HttpStatus.ACCEPTED,
                Message.UNLOCK_USER_SUCCESS,
                null
        );
    }

    @PreAuthorize("hasAuthority('USER_VIEW')")
    @GetMapping("/all")
    public Object getAllUsers(){
        return ResponseUtil.buildResponse(
                HttpStatus.ACCEPTED,
                Message.GET_SUCCESS,
                adminUserService.getAllUsers()
        );
    }

}
