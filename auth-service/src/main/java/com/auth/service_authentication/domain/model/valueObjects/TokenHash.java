package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;

import java.util.Objects;
import java.util.Optional;


public final class TokenHash {

    private final String value;

    private TokenHash(String value){
        this.value = value;
    }

    public static Optional<TokenHash> validate(String value, String field, Notification notification){
        if (value == null){
            notification.addError(new BusinessLogicError(field, field + " cannot be null"));
            return Optional.empty();
        }else if (value.trim().isEmpty()){
            notification.addError(new BusinessLogicError(field, field + " cannot be empty"));
            return Optional.empty();
        }
        return Optional.of(new TokenHash(value));
    }

    public String getValue(){
        return this.value;
    }

    @Override
    public String toString() {
        return "TokenHash{" +
                "value='" + value + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        TokenHash tokenHash = (TokenHash) object;
        return Objects.equals(value, tokenHash.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
