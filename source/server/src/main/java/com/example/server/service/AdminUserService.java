package com.example.server.service;

import com.example.server.DTOs.response.SummaryUserResponse;

import java.util.List;

public interface AdminUserService {
    void lockUser(Long  userId);

    void unlockUser(Long  userId);

    List<SummaryUserResponse> getAllUsers();
}
