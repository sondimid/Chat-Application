package com.example.server.config.WebSocketConfig.HandleCommand;

import com.example.server.entity.UserEntity;
import com.example.server.service.UserService;
import com.example.server.service.provider.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SendHandler implements Handler{
    private final UserProvider userProvider;
    @Override
    public boolean canHandle(StompCommand command) {
        return StompCommand.SEND.equals(command);
    }

    @Override
    public void handle(StompHeaderAccessor accessor) {
        UserEntity user = userProvider.getByAccessor(accessor);
        log.info("User {} send", user.getUsername());
//        accessor.setUser(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));
    }
}
