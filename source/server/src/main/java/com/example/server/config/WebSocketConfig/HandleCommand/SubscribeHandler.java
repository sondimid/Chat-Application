package com.example.server.config.WebSocketConfig.HandleCommand;

import com.example.server.entity.UserEntity;
import com.example.server.service.provider.UserProvider;
import com.example.server.service.validator.UserRoomValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubscribeHandler implements Handler {
    private final UserProvider userProvider;
    private final UserRoomValidator userRoomValidator;

    @Override
    public boolean canHandle(StompCommand command) {
        return StompCommand.SUBSCRIBE.equals(command);
    }

    @Override
    public void handle(StompHeaderAccessor accessor) {
        UserEntity userEntity = userProvider.getByAccessor(accessor);
//        accessor.setUser(new UsernamePasswordAuthenticationToken(userEntity, null, userEntity.getAuthorities()));
    }
}
