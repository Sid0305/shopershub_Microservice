package com.tek.productservice.exception;

public class InValidUserException extends RuntimeException {
    public InValidUserException(String message) {
        super(message);
    }
}
