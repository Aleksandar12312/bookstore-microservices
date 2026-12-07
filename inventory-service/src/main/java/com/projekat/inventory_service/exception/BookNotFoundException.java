package com.projekat.inventory_service.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookNotFoundException extends RuntimeException {
    private String message;
    public BookNotFoundException(String message) {
        super(message);
    }
}
