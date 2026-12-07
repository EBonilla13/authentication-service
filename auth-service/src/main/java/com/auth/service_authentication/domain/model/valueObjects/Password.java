package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;


import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

public final class Password {

    private final String value;
    private static final String PASSWORD = "Password";
    // The password must have a maximum length of 8 characters and must contain at least one number (0-9) and one special
    // character (_@-)
    private static final String REGEX_VALID_PASSWORD = "^(?=.*[0-9])(?=.*[_@-])[a-zA-Z0-9_@-]{8}$";

    // Private construct
    private Password(String value){
        this.value = value;
    }

    // Validates whether a string has a valid password format
    private static boolean isValidPassword(String text){
        return Pattern.matches(REGEX_VALID_PASSWORD, text);
    }

    public static Optional<Password> validate(String value, Notification notification){
        // Validate that the text is neither null nor empty
        if (value == null || value.trim().isEmpty()){
            notification.addError(new BusinessLogicError(PASSWORD, PASSWORD + " field must be required"));
            return Optional.empty();
        }else if (!isValidPassword(value)){
            notification.addError(new BusinessLogicError(PASSWORD, PASSWORD + " field is invalid)"));
            return Optional.empty();
        }
        return Optional.of(new Password(value));
    }

    public String getValue(){
        return this.value;
    }

    @Override
    public String toString() {
        return "Password{" +
                "value='" + value + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Password password = (Password) object;
        return Objects.equals(value, password.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
