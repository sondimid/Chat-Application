package com.example.server.DTOs.response;

import com.example.server.enums.Status;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class Response<T> {
    private int code;
    private String message;
    private T data;
    private Status status;
    private Date timestamp;
}
