package com.example.server.DTOs.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SummaryUserResponse {
    private Long id;
    private String username;

    private String avatarUrl;
}
