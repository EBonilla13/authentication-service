package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;

import java.util.Objects;
import java.util.Optional;

public final class Age {

    private final Short value;
    private static final Short MIN_AGE_DEF = 18;
    private static final Short MAX_AGE_DEF = 120;

    private Age(Short value){
        this.value = value;
    }

    public static Optional<Age> create(Short value, String field, Short minAge, Short maxAge, Notification notification){
        return validate(value, field, minAge, maxAge, notification);
    }

    public static Optional<Age> create(Short value, String field, Notification notification){
        return validate(value, field, MIN_AGE_DEF, MAX_AGE_DEF, notification);
    }

    private static Optional<Age> validate(Short value, String field, Short minAge, Short maxAge, Notification notification){
        if (value == null){
            notification.addError(new BusinessLogicError(field, field + " must not be null"));
            return Optional.empty();
        } else if (value < minAge) {
            notification.addError(new BusinessLogicError(field, Short.toString(value), "The " + field + " cannot be less than " + minAge + " years"));
            return Optional.empty();
        }else if (value > maxAge){
            notification.addError(new BusinessLogicError(field, Short.toString(value), "The " + field + " cannot be greater than " + maxAge + " years"));
            return Optional.empty();
        }
        return Optional.of(new Age(value));
    }

    public Short getValue(){
        return this.value;
    }

    @Override
    public String toString() {
        return "Age{" +
                "value=" + value +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Age age = (Age) object;
        return Objects.equals(value, age.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
