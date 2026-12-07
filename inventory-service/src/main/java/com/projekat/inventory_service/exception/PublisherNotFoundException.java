package com.projekat.inventory_service.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PublisherNotFoundException extends RuntimeException {
    private String message;
    public PublisherNotFoundException(String message) {
        super(message);
    }
}
