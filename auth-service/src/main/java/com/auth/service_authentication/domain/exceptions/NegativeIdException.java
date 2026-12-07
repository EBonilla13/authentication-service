package com.auth.service_authentication.domain.exceptions;

public class NegativeIdException extends RuntimeException{

    public NegativeIdException(String message) {
        super(message);
    }
}
