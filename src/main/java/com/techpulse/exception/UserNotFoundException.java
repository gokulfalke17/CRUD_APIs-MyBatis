package com.techpulse.exception;

public final class UserNotFoundException extends ApiException {

    public UserNotFoundException(String message) {
        super("User with id %s not found".formatted(message));
    }
}
