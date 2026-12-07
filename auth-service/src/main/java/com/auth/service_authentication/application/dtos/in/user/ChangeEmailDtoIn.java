package com.auth.service_authentication.application.dtos.in.user;


import java.util.Objects;

public final class ChangeEmailDtoIn {

    private final String email;

    public ChangeEmailDtoIn(String email){
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "ChangeEmailDtoIn{" +
                "email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        ChangeEmailDtoIn dtoIn = (ChangeEmailDtoIn) object;
        return Objects.equals(email, dtoIn.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }
}
