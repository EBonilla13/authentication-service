package com.auth.service_authentication.domain.model.valueObjects;


import java.util.Objects;
import java.util.UUID;

public final class IdentifierUUID {

    private final UUID id;

    private IdentifierUUID(UUID id){
        this.id = id;
    }

    public static IdentifierUUID validate(UUID id){
        if (id == null)
            return new IdentifierUUID(UUID.randomUUID());

        return new IdentifierUUID(id);
    }

    public UUID getId(){
        return this.id;
    }

    @Override
    public String toString() {
        return "IdentifierUUID{" +
                "id=" + id +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        IdentifierUUID that = (IdentifierUUID) object;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
