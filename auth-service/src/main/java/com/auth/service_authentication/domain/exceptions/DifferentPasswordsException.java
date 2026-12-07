package com.auth.service_authentication.domain.exceptions;

public class DifferentPasswordsException extends RuntimeException{
    public DifferentPasswordsException(String msg){
        super(msg);
    }
}
