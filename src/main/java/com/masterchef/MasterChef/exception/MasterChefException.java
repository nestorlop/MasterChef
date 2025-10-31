package com.masterchef.MasterChef.exception;
import lombok.Getter;
@Getter
public class MasterChefException extends RuntimeException {
    private final String errorCode;
    private final int statusCode;

    public MasterChefException(String message, String errorCode, int statusCode) {
        super(message);
        this.errorCode = errorCode;
        this.statusCode = statusCode;
    }
}