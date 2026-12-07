package com.projekat.catalog_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(value = { AuthorNotFoundException.class })
    public ResponseEntity<ErrorEntity> authorNotFoundException(AuthorNotFoundException ex){
        ErrorEntity errorEntity = new ErrorEntity(ex.getMessage());
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorEntity);
    }

    @ExceptionHandler(value = { BookNotFoundException.class })
    public ResponseEntity<ErrorEntity> bookNotFoundException(BookNotFoundException ex){
        ErrorEntity errorEntity = new ErrorEntity(ex.getMessage());
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorEntity);
    }
}
