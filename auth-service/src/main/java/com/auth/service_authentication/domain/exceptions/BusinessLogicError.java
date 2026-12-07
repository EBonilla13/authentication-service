package com.auth.service_authentication.domain.exceptions;


import java.util.Objects;

public final class BusinessLogicError {

    private final String field;
    private final String value;
    private final String message;

    public BusinessLogicError(String field, String value, String message) {
        this.field = field;
        this.value = value;
        this.message = message;
    }
    public BusinessLogicError(String field, String message){
        this(field, null, message);
    }

    public String getField() {
        return field;
    }

    public String getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "BusinessLogicError{" +
                "field='" + field + '\'' +
                ", value='" + value + '\'' +
                ", message='" + message + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        BusinessLogicError that = (BusinessLogicError) object;
        return Objects.equals(field, that.field) && Objects.equals(value, that.value) && Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, value, message);
    }
}
