package com.auth.service_authentication.domain.model.valueObjects;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class IdentifierUUIDTest {

    @Test
    void shouldReturnValidIdWhenIdIsNotNull(){
        // 1. Arrange
        UUID id = UUID.randomUUID();

        // 2. Act
        IdentifierUUID validId = IdentifierUUID.validate(id);

        // 3. Assert
        assertNotNull(validId);
    }

    @Test
    void shouldReturnGenerateIdWhenIdIsNull(){
        // 1. Arrange
        UUID id = null;

        // 2. Act
        IdentifierUUID validId = IdentifierUUID.validate(id);

        // 3. Assert
        assertNotNull(validId);
    }
}