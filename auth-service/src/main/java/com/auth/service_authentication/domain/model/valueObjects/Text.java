package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;

import java.util.Objects;
import java.util.Optional;

public final class Text {

    private final String value;

    private Text(String value){
        this.value = value;
    }

    public static Optional<Text> validate(String value, String field, Integer maxLength, Notification notification){
        if (value == null || value.trim().isEmpty()){
            notification.addError(new BusinessLogicError(field, value, field + " cannot be null or empty"));
            return Optional.empty();
        } else if (value.length() > maxLength) {
            notification.addError(new BusinessLogicError(field, field + " exceeds the allowed size"));
            return Optional.empty();
        }
        return Optional.of(new Text(value));
    }

    public String getValue(){
        return this.value;
    }

    @Override
    public String toString() {
        return "Text{" +
                "value='" + value + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Text text = (Text) object;
        return Objects.equals(value, text.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
