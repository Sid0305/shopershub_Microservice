package com.tek.serviceorder.exception;

public class InsufficentStockException extends RuntimeException{
    public InsufficentStockException(String msg){
        super(msg);
    }
}
