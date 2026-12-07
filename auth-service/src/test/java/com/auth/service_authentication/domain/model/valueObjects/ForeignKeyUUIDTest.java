package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ForeignKeyUUIDTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldReturnNewValidateForeignKey(){
        // 1. Arrange
        UUID value = UUID.randomUUID();
        String field = "Foreign Key";

        // 2. Act
        Optional<ForeignKeyUUID> validForeignKey = ForeignKeyUUID.validate(value, field, this.notification);

        // 3. Assert
        assertTrue(validForeignKey.isPresent());
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenForeignKeyIsNull(){
        // 1. Arrange
        String field = "Foreign key";

        // 2. Act
        Optional<ForeignKeyUUID> invalidForeignKey = ForeignKeyUUID.validate(null, field, this.notification);

        // 3. Assert
        assertTrue(invalidForeignKey.isEmpty());
        assertTrue(this.notification.hasErrors());
    }
}