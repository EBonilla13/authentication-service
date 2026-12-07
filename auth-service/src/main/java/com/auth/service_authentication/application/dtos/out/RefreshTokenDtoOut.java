package com.auth.service_authentication.application.dtos.out;


import java.time.Instant;
import java.util.Objects;
import java.util.UUID;


public final class RefreshTokenDtoOut {

    private final UUID id;
    private final UUID userId;
    private final String tokenHash;
    private final Instant expiration;
    private final Boolean isRevoked;
    private final Instant createdAt;
    private final Instant updatedAt;

    public RefreshTokenDtoOut(UUID id, UUID userId, String tokenHash, Instant expiration,
                              Boolean isRevoked, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.tokenHash = tokenHash;
        this.expiration = expiration;
        this.isRevoked = isRevoked;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public Instant getExpiration() {
        return expiration;
    }

    public Boolean getRevoked() {
        return isRevoked;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "RefreshTokenResponse{" +
                "id=" + id +
                ", userId=" + userId +
                ", tokenHash='" + tokenHash + '\'' +
                ", expiration=" + expiration +
                ", isRevoked=" + isRevoked +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        RefreshTokenDtoOut that = (RefreshTokenDtoOut) object;
        return Objects.equals(id, that.id) && Objects.equals(userId, that.userId)
                && Objects.equals(tokenHash, that.tokenHash) && Objects.equals(expiration, that.expiration)
                && Objects.equals(isRevoked, that.isRevoked) && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, tokenHash, expiration, isRevoked, createdAt, updatedAt);
    }
}
