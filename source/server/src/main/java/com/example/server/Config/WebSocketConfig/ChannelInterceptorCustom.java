package com.example.server.Config.WebSocketConfig;

import com.example.server.Config.WebSocketConfig.HandleCommand.Handler;
import com.example.server.exception.AppException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ChannelInterceptorCustom implements ChannelInterceptor {
    private final List<Handler> handlers;

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);
        StompCommand command = accessor.getCommand();
        handlers.stream()
                .filter(handler -> handler.canHandle(command))
                .findFirst()
                .ifPresent(handler -> handler.handle(accessor));

        return message; // allow message continue
    }


}
