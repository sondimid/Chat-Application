package com.example.server.config.WebSocketConfig.HandleCommand;

import com.example.server.entity.UserEntity;
import com.example.server.service.provider.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class DisconnectHandler implements Handler{

    private final UserProvider userProvider;

    @Override
    public boolean canHandle(StompCommand command) {
        return StompCommand.DISCONNECT.equals(command);
    }

    @Override
    public void handle(StompHeaderAccessor accessor) {
        UserEntity userEntity = userProvider.getByAccessor(accessor);
        log.info("User {} disconnected", userEntity.getUsername());
    }
}
