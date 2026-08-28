package com.tek.serviceinventory.exception;

public class InsufficentStockException extends RuntimeException{
    public InsufficentStockException(String msg){
        super(msg);
    }
}
