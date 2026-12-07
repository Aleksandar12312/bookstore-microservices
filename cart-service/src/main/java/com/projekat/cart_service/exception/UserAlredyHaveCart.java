package com.projekat.cart_service.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserAlredyHaveCart extends RuntimeException {
    String message;
    public UserAlredyHaveCart(String message) {
        super(message);
    }
}
