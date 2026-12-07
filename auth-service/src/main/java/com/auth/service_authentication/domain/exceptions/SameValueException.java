package com.auth.service_authentication.domain.exceptions;

public class SameValueException extends RuntimeException{
    public SameValueException(String msg){
        super(msg);
    }
}
