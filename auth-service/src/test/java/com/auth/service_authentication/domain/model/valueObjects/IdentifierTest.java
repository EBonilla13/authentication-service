package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class IdentifierTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldReturnNewValidIdentifier(){
        // 1. Arrange
        Integer id = 1234;

        // 2. Act
        Optional<Identifier> validIdentifier = Identifier.validate(id, this.notification);

        // 3. Assert
        assertTrue(validIdentifier.isPresent());
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenIdIsNegativeNumber(){
        // 1. Arrange
        Integer id = -3455;

        // 2. Act
        Optional<Identifier> invalidIdentifier = Identifier.validate(id, this.notification);

        // 3. Assert
        assertTrue(invalidIdentifier.isEmpty());
        assertTrue(this.notification.hasErrors());
    }
}