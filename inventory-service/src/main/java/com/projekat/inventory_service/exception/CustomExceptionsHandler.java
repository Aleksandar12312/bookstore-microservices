package com.projekat.inventory_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class CustomExceptionsHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorEntity> handleBookNotFoundException(BookNotFoundException ex) {
        ErrorEntity er=new ErrorEntity(ex.getMessage());
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(PublisherNotFoundException.class)
    public ResponseEntity<ErrorEntity> handlePublisherNotFoundException(PublisherNotFoundException ex) {
        ErrorEntity er=new ErrorEntity(ex.getMessage());
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }
    public ResponseEntity<ErrorEntity> handleSupplierNotFoundException(SupplierNotFoundException ex) {
        ErrorEntity er=new ErrorEntity(ex.getMessage());
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }
}
