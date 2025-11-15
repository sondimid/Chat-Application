package com.example.server.DTOs.response;

import com.example.server.enums.Message;
import com.example.server.enums.Status;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ResponseUtil {

    public static <T> ResponseEntity<Response<T>> buildResponse(
            HttpStatus status,
            Message message,
            T data
    ) {
        return ResponseEntity.status(status).body(
                Response.<T>builder()
                        .timestamp(new Date())
                        .code(status.value())
                        .message(message.getMessage())
                        .data(data)
                        .status(Status.SUCCESS)
                        .build()
        );
    }
}