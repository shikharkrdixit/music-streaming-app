package com.shikhar.musicstreaming.CustomException;


public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String msg) {
        super(msg);
    }
}
