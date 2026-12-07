package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.valueObjects.Identifier;
import com.auth.service_authentication.domain.model.valueObjects.Text;

import java.util.Objects;
import java.util.Optional;


public final class PermissionModel {

    private final Integer id;
    private final String name;

    private PermissionModel(Integer id, String name){
        this.id = id;
        this.name = name;
    }

    public static PermissionModel restore(Integer id, String name){
        return new PermissionModel(id, name);
    }

    public static PermissionModel validate(Integer id, String name, Notification notification){
        Optional<Identifier> validId = Identifier.validate(id, notification);
        Optional<Text> validName = Text.validate(name, "Permission name", 125, notification);

        if (notification.hasErrors())
            return null;

        return new PermissionModel(validId.get().getId(), validName.get().getValue());
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "PermissionModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        PermissionModel that = (PermissionModel) object;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
