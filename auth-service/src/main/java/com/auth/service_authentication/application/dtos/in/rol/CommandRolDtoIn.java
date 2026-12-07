package com.auth.service_authentication.application.dtos.in.rol;

import java.util.Objects;

public final class CommandRolDtoIn {

    private final String name;

    public CommandRolDtoIn(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "CreateRolRequest{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        CommandRolDtoIn that = (CommandRolDtoIn) object;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
