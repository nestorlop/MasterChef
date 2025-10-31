package com.masterchef.MasterChef.exception;

public class ValidationException extends MasterChefException {
    public ValidationException(String message) {
        super(message, "VALIDATION_ERROR", 400);
    }
}