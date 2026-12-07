package com.projekat.user_service.exception;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserNotFoundException extends RuntimeException {
    String message;
    public UserNotFoundException(String message) {
        super(message);
    }
}
