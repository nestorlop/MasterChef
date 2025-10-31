package com.masterchef.MasterChef.exception;
public class ConflictException extends MasterChefException {
    
    public ConflictException(String message) {
        super(message, "CONFLICT", 409);
    }
}