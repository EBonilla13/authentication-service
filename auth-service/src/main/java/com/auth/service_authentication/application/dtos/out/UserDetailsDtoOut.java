package com.auth.service_authentication.application.dtos.out;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class UserDetailsDtoOut {

    private final UUID userId;
    private final String name;
    private final String lastName;
    private final Short age;
    private final Boolean isActive;
    private final Instant createdAt;
    private final Instant updatedAt;

    public UserDetailsDtoOut(UUID userId, String name, String lastName, Short age,
                             Boolean isActive, Instant createdAt, Instant updatedAt) {
        this.userId = userId;
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getUserId() {
        return userId;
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
        return "UserDetailsResponse{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        UserDetailsDtoOut that = (UserDetailsDtoOut) object;
        return Objects.equals(userId, that.userId) && Objects.equals(name, that.name)
                && Objects.equals(lastName, that.lastName) && Objects.equals(age, that.age)
                && Objects.equals(isActive, that.isActive) && Objects.equals(createdAt, that.createdAt) && Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, name, lastName, age, isActive, createdAt, updatedAt);
    }
}
