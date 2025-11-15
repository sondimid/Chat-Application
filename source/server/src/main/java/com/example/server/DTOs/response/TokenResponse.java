package com.example.server.DTOs.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TokenResponse {
    private String accessToken;

    private String refreshToken;
}
