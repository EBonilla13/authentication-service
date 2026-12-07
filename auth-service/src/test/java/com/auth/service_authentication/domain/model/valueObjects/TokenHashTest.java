package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TokenHashTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldReturnValidTokenHash(){
        // 1. Arrange
        String hashToken = "-este09es3un_hash=De45Prueba", field = "Token hash";

        // 2. Act
        Optional<TokenHash> validTokenHash = TokenHash.validate(hashToken, field, this.notification);

        // 3. Assert
        assertTrue(validTokenHash.isPresent());
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenTokenHashIsNull(){
        // 1. Arrange
        String hashToken = null, field = "Token hash";

        // 2. Act
        Optional<TokenHash> validTokenHash = TokenHash.validate(hashToken, field, this.notification);

        // 3. Assert
        assertTrue(validTokenHash.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenTokenHashIsEmpty(){
        // 1. Arrange
        String hashToken = "", field = "Token hash";

        // 2. Act
        Optional<TokenHash> validTokenHash = TokenHash.validate(hashToken, field, this.notification);

        // 3. Assert
        assertTrue(validTokenHash.isEmpty());
        assertTrue(this.notification.hasErrors());
    }
}