package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.valueObjects.*;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public final class RefreshTokenModel {

    private final UUID id;
    private final UUID userId;
    private final String tokenHash;
    private final Instant expirationDate;
    private final Boolean isRevoked;

    private RefreshTokenModel(UUID id, UUID userId, String tokenHash, Instant expirationDate, Boolean isRevoked){
        this.id = id;
        this.userId = userId;
        this.tokenHash = tokenHash;
        this.expirationDate = expirationDate;
        this.isRevoked = isRevoked;
    }

    public static RefreshTokenModel restore(UUID id, UUID userId, String tokenHash,
                                            Instant expirationDate, Boolean isRevoked){
        return new RefreshTokenModel(id, userId, tokenHash, expirationDate, isRevoked);
    }

    public static RefreshTokenModel create(UUID userId, Notification notification){

            UUID validId = IdentifierUUID.validate(null).getId();
            Optional<ForeignKeyUUID> validUserId = ForeignKeyUUID.validate(userId, "User Id", notification);
            Instant validExpiration = Expiration.create().getValue();
            Boolean isRevoked = false;

            if (notification.hasErrors())
                return null;

            return new RefreshTokenModel(validId, validUserId.get().getValue(), null, validExpiration, isRevoked);
    }

    public static boolean hasExpired(Instant date){
        return !Instant.now().isBefore(date);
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

    public Instant getExpirationDate() {
        return expirationDate;
    }

    public Boolean getRevoked() {
        return isRevoked;
    }

    @Override
    public String toString() {
        return "RefreshTokenModel{" +
                "id=" + id +
                ", userId=" + userId +
                ", tokenHash='" + tokenHash + '\'' +
                ", expirationDate=" + expirationDate +
                ", isRevoked=" + isRevoked +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        RefreshTokenModel that = (RefreshTokenModel) object;
        return Objects.equals(id, that.id) && Objects.equals(userId, that.userId)
                && Objects.equals(tokenHash, that.tokenHash) && Objects.equals(expirationDate, that.expirationDate)
                && Objects.equals(isRevoked, that.isRevoked);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, tokenHash, expirationDate, isRevoked);
    }
}
