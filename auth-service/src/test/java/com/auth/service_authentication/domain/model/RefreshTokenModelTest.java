package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.valueObjects.TokenHash;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RefreshTokenModelTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldRestoreRefreshTokenFromDataBase(){
        // 1. Arrange
        UUID id = UUID.randomUUID(), userId = UUID.randomUUID();
        String tokenHash = "esteEs0un23Token98Valido";
        Instant expirationDate = Instant.now().plusMillis(1000L * 60L * 15L);
        Boolean isRevoked = false;

        // 2. Act
        RefreshTokenModel restoreRefreshToken = RefreshTokenModel.restore(id, userId, tokenHash, expirationDate, isRevoked);

        // 3. Assert
        assertNotNull(restoreRefreshToken);
    }

    @Test
    void shouldCreateValidRefreshTokenModel(){
        // 1. Arrange
        UUID userId = UUID.randomUUID();

        // 2. Act
        RefreshTokenModel restoreRefreshToken = RefreshTokenModel.create(userId, this.notification);

        // 3. Assert
        assertNotNull(restoreRefreshToken);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddValidationErrorsWhenCreateRefreshToken(){
        // 1. Arrange
        UUID userId = null;

        // 2. Act
        RefreshTokenModel restoreRefreshToken = RefreshTokenModel.create(userId, this.notification);

        // 3. Assert
        assertNull(restoreRefreshToken);
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldReturnFalseWhenItIsNotRevoked(){
        // 1. Arrange
        Instant expirationDate = Instant.now().plusMillis(1000L * 60L * 10L);

        // 2. Act
        boolean hasExpired = RefreshTokenModel.hasExpired(expirationDate);

        // 3. Assert
        assertFalse(hasExpired);
    }

    @Test
    void shouldReturnTrueWhenItIsRevoked(){
        // 1. Arrange
        Instant expirationDate = Instant.now().minusMillis(1000L * 60L * 10L);

        // 2. Act
        boolean hasExpired = RefreshTokenModel.hasExpired(expirationDate);

        // 3. Assert
        assertTrue(hasExpired);
    }
}