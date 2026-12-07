package com.auth.service_authentication.domain.exceptions;

public class DuplicateValueException extends RuntimeException{

    public DuplicateValueException(String message){
        super(message);
    }

}
