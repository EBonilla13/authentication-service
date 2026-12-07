package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UsernameTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldReturnValidUsername(){
        // 1. Arrange
        String username = "EmployeeWarehouse283";

        // 2. Act
        Optional<Username> validUsername = Username.validate(username, this.notification);

        // 3. Assert
        assertTrue(validUsername.isPresent());
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenUsernameIsNull(){
        // 1. Arrange
        String username = null;

        // 2. Act
        Optional<Username> validUsername = Username.validate(username, this.notification);

        // 3. Assert
        assertTrue(validUsername.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenUsernameIsEmpty(){
        // 1. Arrange
        String username = " ";

        // 2. Act
        Optional<Username> validUsername = Username.validate(username, this.notification);

        // 3. Assert
        assertTrue(validUsername.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenUsernameIsSmallerThanMinSize(){
        // 1. Arrange
        String username = "user";

        // 2. Act
        Optional<Username> invalidUsername = Username.validate(username, this.notification);

        // 3. Assert
        assertTrue(invalidUsername.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenUsernameExceedsMaxSize(){
        // 1. Arrange
        String username = "@@este@es_un-username.invalido-que.supera23el.tamano0maximo_permitido-que-es-de_ciento_cincuenta_caracteres-12345678910-acbdefghijklmnopqrstuvwxyz-_.@3";

        // 2. Act
        Optional<Username> validUsername = Username.validate(username, this.notification);

        // 3. Assert
        assertTrue(validUsername.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenUsernameHasFormatInvalid(){
        // 1. Arrange
        String username = "@12_Employee!90";

        // 2. Act
        Optional<Username> validUsername = Username.validate(username, this.notification);

        // 3. Assert
        assertTrue(validUsername.isEmpty());
        assertTrue(this.notification.hasErrors());
    }
}