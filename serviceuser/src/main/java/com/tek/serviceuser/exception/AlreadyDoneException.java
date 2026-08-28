package com.tek.serviceuser.exception;

public class AlreadyDoneException extends RuntimeException{
    public AlreadyDoneException(String msg){
        super(msg);
    }
}
