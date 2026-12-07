package com.projekat.order_service.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WrongStatusException extends RuntimeException {
    private String message;
    public WrongStatusException(String message) {
        super(message);
    }
}
