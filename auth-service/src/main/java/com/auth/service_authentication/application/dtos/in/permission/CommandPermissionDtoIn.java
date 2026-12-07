package com.auth.service_authentication.application.dtos.in.permission;


import java.util.Objects;

public final class CommandPermissionDtoIn {

    private final String name;

    public CommandPermissionDtoIn(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "CreatePermissionRequest{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        CommandPermissionDtoIn that = (CommandPermissionDtoIn) object;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
