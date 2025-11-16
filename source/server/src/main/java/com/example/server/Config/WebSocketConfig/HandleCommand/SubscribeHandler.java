package com.example.server.Config.WebSocketConfig.HandleCommand;

import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.service.provider.UserProvider;
import com.example.server.service.validator.UserRoomValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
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
        String destination = accessor.getDestination();
        if (destination != null) {
            if (destination.startsWith("/topic/")) {
                // subscribe group
                Long roomId = Long.parseLong(destination.substring(7));
                userRoomValidator.validateUserInRoom(roomId, userEntity);
            } else {
                log.info("User {} subscribed to personal channel: {}", userEntity.getUsername(), destination);
            }
        }
    }
}
