package com.auth.service_authentication.application.dtos.in.user;


import java.util.Objects;

public final class ChangeUsernameDtoIn {

    private final String username;

    public ChangeUsernameDtoIn(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return "ChangeUsernameDtoIn{" +
                "username='" + username + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        ChangeUsernameDtoIn dtoIn = (ChangeUsernameDtoIn) object;
        return Objects.equals(username, dtoIn.username);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(username);
    }
}
