package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;

import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

public final class Email {

    private final String email;
    private static final Integer MAX_LENGTH_EMAIL = 255;
    private static final String EMAIL = "Email";
    private static final String REGEX_EMAIL = "^[a-zA-Z0-9-._]+@[a-zA-Z0-9]+(?:\\.[a-zA-Z]+)+$";

    private Email(String email){
        this.email = email;
    }

    public static Optional<Email> validate(String email, Notification notification){
        if (email == null || email.isBlank()){
            notification.addError(new BusinessLogicError(EMAIL, null, "The field is required"));
            return Optional.empty();
        }else if (email.length() > MAX_LENGTH_EMAIL){
            notification.addError(new BusinessLogicError(EMAIL, email, "The email exceeds the allowed size"));
            return Optional.empty();
        }else if (!Pattern.matches(REGEX_EMAIL, email)){
            notification.addError(new BusinessLogicError(EMAIL, email, "Format is invalid"));
            return Optional.empty();
        }
        return Optional.of(new Email(email));
    }

    public String getEmail(){
        return this.email;
    }

    @Override
    public String toString() {
        return "Email{" +
                "email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Email email1 = (Email) object;
        return Objects.equals(email, email1.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }
}
