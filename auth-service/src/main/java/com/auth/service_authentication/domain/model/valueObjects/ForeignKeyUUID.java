package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;


public final class ForeignKeyUUID {

    private final UUID value;

    private ForeignKeyUUID(UUID value){
        this.value = value;
    }

    public static Optional<ForeignKeyUUID> validate(UUID value, String field, Notification notification){
        if (value == null){
            notification.addError(new BusinessLogicError(field, field + " must not be null"));
            return Optional.empty();
        }
        return Optional.of(new ForeignKeyUUID(value));
    }

    public UUID getValue(){
        return this.value;
    }

    @Override
    public String toString() {
        return "ForeignKeyUUID{" +
                "value=" + value +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        ForeignKeyUUID that = (ForeignKeyUUID) object;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
