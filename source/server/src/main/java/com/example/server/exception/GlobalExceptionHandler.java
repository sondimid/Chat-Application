package com.example.server.exception;

import com.example.server.DTOs.response.Response;
import com.example.server.enums.Status;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.LockedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Date;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(value = AccessDeniedException.class)
    ResponseEntity<Response<?>> handleAccessDeniedException(AccessDeniedException exception) {
        log.error(exception.getMessage());
        Response<?> response = Response.builder()
                .code(ErrorCode.UNAUTHORIZED.getCode())
                .message(ErrorCode.UNAUTHORIZED.getMessage())
                .status(Status.FAILURE)
                .timestamp(new Date()).build();
        return ResponseEntity.status(response.getCode()).body(response);
    }

    @ExceptionHandler(value = AppException.class)
    ResponseEntity<Response<?>> handleAppException(AppException exception) {
        log.error(exception.getMessage());
        Response<?> response = Response.builder()
                .code(exception.getErrorCode().getCode())
                .message(exception.getMessage())
                .status(Status.FAILURE)
                .timestamp(new Date()).build();
        return ResponseEntity.status(response.getCode()).body(response);
    }

    @ExceptionHandler(value = LockedException.class)
    ResponseEntity<Response<?>> handleLockedException(LockedException exception) {
        log.error(exception.getMessage());
        Response<?> response = Response.builder()
                .code(ErrorCode.ACCOUNT_LOCKED.getCode())
                .message(ErrorCode.ACCOUNT_LOCKED.getMessage())
                .timestamp(new Date())
                .status(Status.FAILURE).build();
        return ResponseEntity.status(response.getCode()).body(response);
    }
}
