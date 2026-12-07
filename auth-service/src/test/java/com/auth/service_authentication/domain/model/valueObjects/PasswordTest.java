package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class PasswordTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldReturnValidPassword(){
        // 1. Arrange
        String password = "Valid@34";

        // 2. Act
        Optional<Password> validPassword = Password.validate(password, this.notification);

        // 3. Assert
        assertTrue(validPassword.isPresent());
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenPasswordIsNull(){
        // 1. Arrange
        String password = null;

        // 2. Act
        Optional<Password> invalidPassword = Password.validate(password, this.notification);

        // 3. Assert
        assertTrue(invalidPassword.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenPasswordIsEmpty(){
        // 1. Arrange
        String password = " ";

        // 2. Act
        Optional<Password> invalidPassword = Password.validate(password, this.notification);

        // 3. Assert
        assertTrue(invalidPassword.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenPasswordDoesNotContainAnyNumber(){
        // 1. Arrange
        String password = "__Valid.";

        // 2. Act
        Optional<Password> invalidPassword = Password.validate(password, this.notification);

        // 3. Assert
        assertTrue(invalidPassword.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenPasswordDoesNotContainASpecialCharacter(){
        // 1. Arrange
        String password = "Valid768";

        // 2. Act
        Optional<Password> invalidPassword = Password.validate(password, this.notification);

        // 3. Assert
        assertTrue(invalidPassword.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenPasswordDoesNotContainLetters(){
        // 1. Arrange
        String password = "@90902._";

        // 2. Act
        Optional<Password> invalidPassword = Password.validate(password, this.notification);

        // 3. Assert
        assertTrue(invalidPassword.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenPasswordHasAnInvalidLength(){
        // 1. Arrange
        String password = "Valid@1";

        // 2. Act
        Optional<Password> invalidPassword = Password.validate(password, this.notification);

        // 3. Assert
        assertTrue(invalidPassword.isEmpty());
        assertTrue(this.notification.hasErrors());
    }
}