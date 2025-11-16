package com.example.server.Config.WebSocketConfig.HandleCommand;

import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;

@Component
public class PublishHandler implements Handler{
    @Override
    public boolean canHandle(StompCommand command) {
        return true;
    }

    @Override
    public void handle(StompHeaderAccessor accessor) {

    }
}
