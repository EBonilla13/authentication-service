package com.auth.service_authentication.application.dtos.in.userdetails;

import java.util.Objects;

public final class CreateUserDetailsDtoIn {

    private final String name;
    private final String lastName;
    private final Short age;

    public CreateUserDetailsDtoIn(String name, String lastName, Short age) {
        this.name = name;
        this.lastName = lastName;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public Short getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "CreateUserDetailsRequest{" +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        CreateUserDetailsDtoIn that = (CreateUserDetailsDtoIn) object;
        return Objects.equals(name, that.name) && Objects.equals(lastName, that.lastName)
                && Objects.equals(age, that.age);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, lastName, age);
    }
}
