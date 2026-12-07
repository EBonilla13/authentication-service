package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;

import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

public final class Username {

    private final String name;
    private static final int MIN_LENGTH_USERNAME = 5;
    private static final int MAX_LENGTH_USERNAME = 150;
    private static final String USERNAME = "Username";
    private static final String REGEX_USERNAME = "^[a-zA-Z0-9_@-]+$";

    // Private construct
    private Username(String name){
        this.name = name;
    }

    public static Optional<Username> validate(String name, Notification notification){
        if (name == null || name.trim().isEmpty()) {
            notification.addError(new BusinessLogicError(USERNAME, null, "The " + USERNAME + " field is required"));
            return Optional.empty();
        } else if (name.length() < MIN_LENGTH_USERNAME){
            notification.addError(new BusinessLogicError(USERNAME, name, "The " + USERNAME + " field is smaller than the minimum size"));
            return Optional.empty();
        }else if (name.length() > MAX_LENGTH_USERNAME){
            notification.addError(new BusinessLogicError(USERNAME, name, "The " + USERNAME + " field exceeds the allowed size"));
            return Optional.empty();
        }else if (!Pattern.matches(REGEX_USERNAME, name)){
            notification.addError(new BusinessLogicError(USERNAME, name, "The " + USERNAME + " field contains invalid characters"));
            return Optional.empty();
        }
        return Optional.of(new Username(name));
    }

    public String getUsername(){
        return this.name;
    }

    @Override
    public String toString() {
        return "Username{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Username username = (Username) object;
        return Objects.equals(name, username.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
