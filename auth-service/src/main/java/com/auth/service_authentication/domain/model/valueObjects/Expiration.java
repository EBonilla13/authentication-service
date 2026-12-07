package com.auth.service_authentication.domain.model.valueObjects;


import java.time.Instant;
import java.util.Objects;


public final class Expiration {

    private final Instant value;
    private static final Long EXPIRES_TIME = 1000L * 60L * 60L * 24L * 15L; // 15 days

    private Expiration(Instant value){
        this.value = value;
    }

    public static Expiration create(){
        return new Expiration(Instant.now().plusMillis(EXPIRES_TIME));
    }

    public Instant getValue(){
        return this.value;
    }

    @Override
    public String toString() {
        return "Expiration{" +
                "value=" + value +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Expiration that = (Expiration) object;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
