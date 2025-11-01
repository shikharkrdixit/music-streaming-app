package com.shikhar.musicstreaming.CustomException;

public class ValidationException extends RuntimeException {
    public ValidationException(String msg) {
        super(msg);
    }
}
