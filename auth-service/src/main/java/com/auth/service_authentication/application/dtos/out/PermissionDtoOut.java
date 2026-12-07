package com.auth.service_authentication.application.dtos.out;

import java.util.Objects;

public final class PermissionDtoOut {

    private final Integer id;
    private final String name;

    public PermissionDtoOut(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "PermissionDtoOut{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        PermissionDtoOut that = (PermissionDtoOut) object;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}