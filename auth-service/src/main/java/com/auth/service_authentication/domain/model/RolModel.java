package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.valueObjects.Identifier;
import com.auth.service_authentication.domain.model.valueObjects.Text;

import java.util.Objects;
import java.util.Optional;

public final class RolModel {

    private final Integer id;
    private final String name;
    private static final int LENGTH_NAME = 75;
    private static final String FIELD = "Rol name";

    private RolModel(Integer id, String name){
        this.id = id;
        this.name = name;
    }

    // Restore a rol from database
    public static RolModel restore(Integer id, String name){
        return new RolModel(id, name);
    }

    // Validate a new rol or a update.
    public static RolModel validate(Integer id, String name, Notification notification){
        Optional<Identifier> validId = Identifier.validate(id, notification);
        Optional<Text> validName = Text.validate(name, FIELD, LENGTH_NAME, notification);

        if (notification.hasErrors())
            return null;

        return new RolModel(validId.get().getId(), validName.get().getValue());
    }

    public static String validName(String value, Notification notification){
        Optional<Text> validValue = Text.validate(value, FIELD, LENGTH_NAME, notification);

        if (validValue.isEmpty() && notification.hasErrors())
            return null;

        return validValue.get().getValue();
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "RolModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        RolModel rolModel = (RolModel) object;
        return Objects.equals(id, rolModel.id) && Objects.equals(name, rolModel.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
