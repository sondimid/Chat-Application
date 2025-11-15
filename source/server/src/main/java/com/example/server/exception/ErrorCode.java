package com.example.server.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    RESOURCE_NOT_FOUND(404, "Resource not found", HttpStatus.NOT_FOUND),
    USER_EXISTED(400, "User existed", HttpStatus.BAD_REQUEST),
    USERNAME_INVALID(400, "Username must be at least {min} characters", HttpStatus.BAD_REQUEST),
    INVALID_PASSWORD(400, "Password Incorrect", HttpStatus.BAD_REQUEST),
    PASSWORD_NOT_MATCH(400, "Password does not match", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(404, "User not existed", HttpStatus.NOT_FOUND),
    UNAUTHENTICATED(401, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(403, "You do not have permission", HttpStatus.FORBIDDEN),
    USERNAME_PASSWORD_INVALID(400, "Username or password is invalid", HttpStatus.BAD_REQUEST),
    INVALID_TOKEN(401, "Invalid token", HttpStatus.BAD_REQUEST),
    TOKEN_EXPIRED(401, "Token_Expired", HttpStatus.BAD_REQUEST),
    ACCOUNT_LOCKED(401, "Account locked", HttpStatus.FORBIDDEN),
    IMAGE_SIZE_INVALID(400, "Image size invalid", HttpStatus.BAD_REQUEST),
    OWNER_NOT_FOUND(404, "Owner not found", HttpStatus.NOT_FOUND),
    ROOM_NOT_FOUND(404, "Room not found", HttpStatus.NOT_FOUND),
    USER_NOT_IN_ROOM(404, "This user not in room", HttpStatus.NOT_FOUND),
    USER_ALREADY_IN_ROOM(400, "This user is already in room", HttpStatus.BAD_REQUEST),
    STATUS_NOT_FOUND(404, "Status not found", HttpStatus.NOT_FOUND),
    COMMAND_SOCKET_NOT_FOUND(404, "Command socket not found", HttpStatus.NOT_FOUND),
    ;

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;
}
