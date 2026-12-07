package com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import javax.validation.ConstraintViolation;

@RequiredArgsConstructor
@Getter
@ToString
@EqualsAndHashCode
public final class ErrorResponse {

    private final String field;
    private final String message;

    public ErrorResponse(ConstraintViolation<?> cv){
        var path = cv.getPropertyPath().toString();

        this.field = path.substring(path.lastIndexOf(".") + 1);
        this.message = cv.getMessage();
    }
}
