package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TextTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldReturnValidText(){
        // 1. Arrange
        String text = "jose omar", field = "Name";
        Integer maxLength = 25;

        // 2. Act
        Optional<Text> validText = Text.validate(text, field, maxLength, this.notification);

        // 3. Assert
        assertTrue(validText.isPresent());
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenTextIsNull(){
        // 1. Arrange
        String text = null, field = "Name";
        Integer maxLength = 25;

        // 2. Act
        Optional<Text> validText = Text.validate(text, field, maxLength, this.notification);

        // 3. Assert
        assertTrue(validText.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenTextIsEmpty(){
        // 1. Arrange
        String text = " ", field = "Name";
        Integer maxLength = 50;

        // 2. Act
        Optional<Text> validText = Text.validate(text, field, maxLength, this.notification);

        // 3. Assert
        assertTrue(validText.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenTextExceedsMaxLength(){
        // 1. Arrange
        String text = "rogelio mariano gonzalez hernandez gonzalez hernandez", field = "Name";
        Integer maxLength = 50;

        // 2. Act
        Optional<Text> validText = Text.validate(text, field, maxLength, this.notification);

        // 3. Assert
        assertTrue(validText.isEmpty());
        assertTrue(this.notification.hasErrors());
    }
}