package com.example.server.config.WebSocketConfig.HandleCommand;

import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;

public class PublishHandler implements Handler{
    @Override
    public boolean canHandle(StompCommand command) {
        return true;
    }

    @Override
    public void handle(StompHeaderAccessor accessor) {

    }
}
