package com.auth.service_authentication.application.dtos.in.refreshtoken;

import java.util.Objects;
import java.util.UUID;

public final class CreateRefreshTokenDtoIn {

    private final UUID userId;

    public CreateRefreshTokenDtoIn(UUID userId) {
        this.userId = userId;
    }

    public UUID getUserId() {
        return userId;
    }

    @Override
    public String toString() {
        return "CreateRefreshTokenDtoIn{" +
                "userId=" + userId +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        CreateRefreshTokenDtoIn that = (CreateRefreshTokenDtoIn) object;
        return Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(userId);
    }
}