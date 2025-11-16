package com.example.server.config.WebSocketConfig.HandleCommand;

import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;

public interface Handler {
    boolean canHandle(StompCommand command);

    void handle(StompHeaderAccessor accessor);
}
