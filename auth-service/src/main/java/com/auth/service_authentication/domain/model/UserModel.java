package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.valueObjects.*;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;


public final class UserModel {

    private final UUID id;
    private final String email;
    private final String username;
    private final String password;
    private final Boolean isActive;


    // Private constructor
    private UserModel(UUID id, String email, String username, String password, Boolean isActive) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.isActive = isActive;
    }

    private UserModel(UUID id, String email, String username, Boolean isActive){
        this(id, email, username, null, isActive);
    }

    // Restore from database
    public static UserModel restore(UUID id, String email, String username, Boolean isActive){
        return new UserModel(id, email, username, isActive);
    }

    // Validate each attribute of a new user or an update
    public static UserModel create(String email, String username, String password,
                                   Notification notification){

        UUID validId = IdentifierUUID.validate(null).getId();
        Optional<Email> validEmail = Email.validate(email, notification);
        Optional<Username> validUsername = Username.validate(username, notification);
        Optional<Password> validPass = Password.validate(password, notification);
        Boolean isActive = true;

        if (notification.hasErrors())
            return null;

        return new UserModel(validId, validEmail.get().getEmail(), validUsername.get().getUsername(),
                validPass.get().getValue(), isActive);
    }

    // It only validates the new password before updating it
    public static String validPassword(String value, Notification notification){
        Optional<Password> valid = Password.validate(value, notification);

        if (valid.isEmpty() && notification.hasErrors())
            return null;

        return valid.get().getValue();
    }

    // It only validates the new username before updating it
    public static String validUsername(String value, Notification notification){
        Optional<Username> validUsername = Username.validate(value, notification);

        if (validUsername.isEmpty() && notification.hasErrors())
            return null;

        return validUsername.get().getUsername();
    }

    // This method only validates the new email
    public static String validEmail(String value, Notification notification){
        Optional<Email> validEmail = Email.validate(value, notification);

        if (validEmail.isEmpty() && notification.hasErrors())
            return null;

        return validEmail.get().getEmail();
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Boolean getActive() {
        return isActive;
    }

    @Override
    public String toString() {
        return "UserModel{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", isActive=" + isActive +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        UserModel userModel = (UserModel) object;
        return Objects.equals(id, userModel.id) && Objects.equals(email, userModel.email)
                && Objects.equals(username, userModel.username) && Objects.equals(password, userModel.password)
                && Objects.equals(isActive, userModel.isActive);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, username, password, isActive);
    }
}
