package com.techpulse.exception;

public sealed class ApiException extends RuntimeException
        permits UserNotFoundException {

    protected ApiException(String message) {
        super(message, new RuntimeException());
    }
}
