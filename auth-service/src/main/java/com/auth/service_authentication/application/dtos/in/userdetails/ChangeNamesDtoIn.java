package com.auth.service_authentication.application.dtos.in.userdetails;

import java.util.Objects;

public class ChangeNamesDtoIn {

    private final String name;
    private final String lastName;

    public ChangeNamesDtoIn(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public String toString() {
        return "ChangeNamesDtoIn{" +
                "name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        ChangeNamesDtoIn that = (ChangeNamesDtoIn) object;
        return Objects.equals(name, that.name) && Objects.equals(lastName, that.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, lastName);
    }
}
