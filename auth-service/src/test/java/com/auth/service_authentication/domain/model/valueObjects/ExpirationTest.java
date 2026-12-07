package com.auth.service_authentication.domain.model.valueObjects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpirationTest {

    @Test
    void shouldCreateExpiration(){
        // 1. Arrange
        // 2. Act
        Expiration validValue = Expiration.create();

        // 3. Assert
        assertNotNull(validValue);
    }
}