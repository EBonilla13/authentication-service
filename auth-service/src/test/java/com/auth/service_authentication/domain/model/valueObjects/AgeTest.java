package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AgeTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldReturnValidAgeWithAllParams(){
        // 1. Arrange
        Short age = 34, minAge = 16, maxAge = 64;
        String field = "Age";

        // 2. Act
        Optional<Age> validAge = Age.create(age, field, minAge, maxAge, notification);

        // 3. Assert
        assertFalse(validAge.isEmpty());
        assertFalse(notification.hasErrors());
    }

    @Test
    void shouldReturnValidAgeWithSomeParams(){
        // 1. Arrange
        Short age = 34;
        String field = "Age";

        // 2. Act
        Optional<Age> validAge = Age.create(age, field, notification);

        // 3. Assert
        assertFalse(validAge.isEmpty());
        assertFalse(notification.hasErrors());
    }

    @Test
    void shouldAddANotificationByAgeNull(){
        // 1. Arrange
        Short age = null;
        String field = "Age";

        // 2. Act
        Optional<Age> validAge = Age.create(null, field, notification);

        // 3. Assert
        assertTrue(validAge.isEmpty());
        assertTrue(notification.hasErrors());
    }

    @Test
    void shouldAddANotificationWhenAgeBelowMinAge(){
        // 1. Arrange
        Short age = 15, minAge = 16, maxAge = 50;
        String field = "Age";

        // 2. Act
        Optional<Age> validAge = Age.create(age, field, minAge, maxAge, notification);

        // 3. Assert
        assertTrue(validAge.isEmpty());
        assertTrue(notification.hasErrors());
    }

    @Test
    void shouldAddANotificationWhenAgeExceedsMaxAge(){
        // 1. Arrange
        Short age = 61, minAge = 16, maxAge = 50;
        String field = "Age";

        // 2. Act
        Optional<Age> validAge = Age.create(age, field, minAge, maxAge, notification);

        // 3. Assert
        assertTrue(validAge.isEmpty());
        assertTrue(notification.hasErrors());
    }
}