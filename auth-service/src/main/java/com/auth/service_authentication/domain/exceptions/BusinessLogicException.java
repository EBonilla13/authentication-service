package com.auth.service_authentication.domain.exceptions;

import java.util.List;

public class BusinessLogicException extends RuntimeException{

    private final List<BusinessLogicError> errors;

    public BusinessLogicException(List<BusinessLogicError> errors) {
        super("There is one or more validation errors.");
        this.errors = List.copyOf(errors);
    }

    public List<BusinessLogicError> getErrors() {
        return this.errors;
    }
}
