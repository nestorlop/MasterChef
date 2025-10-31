package com.masterchef.MasterChef.model.dto.Response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ErrorResponse {
    private LocalDateTime timestamp;
    private String message;
    private String errorCode;
    private int statusCode;
    private String path;

    public ErrorResponse(String message, String errorCode, int statusCode, String path) {
        this.timestamp = LocalDateTime.now();
        this.message = message;
        this.errorCode = errorCode;
        this.statusCode = statusCode;
        this.path = path;
    }
}