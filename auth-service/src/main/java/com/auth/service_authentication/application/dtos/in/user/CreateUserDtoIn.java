package com.auth.service_authentication.application.dtos.in.user;


import java.util.Objects;

public final class CreateUserDtoIn {

    private final String username;
    private final String email;
    private final String password;

    public CreateUserDtoIn(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "CreateUserDtoIn{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        CreateUserDtoIn dtoIn = (CreateUserDtoIn) object;
        return Objects.equals(username, dtoIn.username) && Objects.equals(email, dtoIn.email) && Objects.equals(password, dtoIn.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, email, password);
    }
}
