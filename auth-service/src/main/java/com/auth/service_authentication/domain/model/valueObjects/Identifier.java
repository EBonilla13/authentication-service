package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.BusinessLogicError;
import com.auth.service_authentication.domain.exceptions.Notification;

import java.util.Objects;
import java.util.Optional;

public final class Identifier {

    private final Integer id;
    private  static final String ID = "Id";

    private Identifier(Integer id){
        this.id = id;
    }

    public static Optional<Identifier> validate(Integer id, Notification notification){
        if (id != null && id <= 0 ) {
            notification.addError(new BusinessLogicError(ID, String.valueOf(id), ID + " must not be zero or less"));
            return Optional.empty();
        }
        return Optional.of(new Identifier(id));
    }

    public Integer getId(){
        return this.id;
    }

    @Override
    public String toString() {
        return "Identifier{" +
                "id=" + id +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Identifier that = (Identifier) object;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
