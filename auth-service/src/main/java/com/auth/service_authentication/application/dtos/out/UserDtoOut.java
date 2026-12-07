package com.auth.service_authentication.application.dtos.out;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class UserDtoOut {

    private final UUID id;
    private final String username;
    private final String email;
    private final Boolean isActive;
    private final Instant createdAt;
    private final Instant updatedAt;

    public UserDtoOut(UUID id, String username, String email,
                      Boolean isActive, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public Boolean getActive() {
        return isActive;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "UserDtoOut{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        UserDtoOut that = (UserDtoOut) object;
        return Objects.equals(id, that.id) && Objects.equals(username, that.username)
                && Objects.equals(email, that.email) && Objects.equals(isActive, that.isActive)
                && Objects.equals(createdAt, that.createdAt) && Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username, email, isActive, createdAt, updatedAt);
    }
}
