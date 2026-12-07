package com.projekat.cart_service.exception;

import com.projekat.cart_service.model.Cart;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(UserAlredyHaveCart.class)
    public ResponseEntity<ErrorEntity> handleUserAlredyHaveCart(UserAlredyHaveCart ex) {
        ErrorEntity errorEntity = new ErrorEntity(ex.getMessage());
        return new ResponseEntity<ErrorEntity>(errorEntity,HttpStatus.CONFLICT);
    }
}
