package com.tek.serviceinventory.exception;



import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@RestControllerAdvice
@SuppressWarnings("unused")
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handle(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        AtomicInteger atomicInteger = new AtomicInteger();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            atomicInteger.getAndIncrement();
            String errorNumber = "Error " + atomicInteger.get();
            String errorMessage = error.getDefaultMessage();
            errors.put(errorNumber, errorMessage);
        });
        log.error(errors.toString());
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handle(HttpMessageNotReadableException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        String errorNumber = "Error 1";
        String errorMessage = ex.getMessage();
        errors.put(errorNumber, errorMessage);
        log.error(errors.toString());
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<Map<String, String>> handle(DataNotFoundException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        String errorNumber = "Error 1";
        String errorMessage = ex.getMessage();
        errors.put(errorNumber, errorMessage);
        log.error(errors.toString());
        return new ResponseEntity<>(errors, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidDeductException.class)
    public ResponseEntity<Map<String, String>> handle(InvalidDeductException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        String errorNumber = "Error 1";
        String errorMessage = ex.getMessage();
        errors.put(errorNumber, errorMessage);
        log.error(errors.toString());
        return new ResponseEntity<>(errors, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InsufficentStockException.class)
    public ResponseEntity<Map<String, String>> handle(InsufficentStockException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        String errorNumber = "Error 1";
        String errorMessage = ex.getMessage();
        errors.put(errorNumber, errorMessage);
        log.error(errors.toString());
        return new ResponseEntity<>(errors, HttpStatus.NOT_FOUND);
    }

}
