package com.projekat.inventory_service.exception;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SupplierNotFoundException extends RuntimeException {
    private String message;
    public SupplierNotFoundException(String message) {
        super(message);
    }
}
