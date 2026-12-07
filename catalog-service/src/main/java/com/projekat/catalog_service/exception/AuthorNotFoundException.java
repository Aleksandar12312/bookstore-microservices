package com.projekat.catalog_service.exception;

import lombok.Getter;



@Getter
public class AuthorNotFoundException extends RuntimeException {
    private String message;
    public AuthorNotFoundException(String message) {
        super(message);
    }
}
