package com.auth.service_authentication.domain.model.valueObjects;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class EmailTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldCreateAValidEmail(){
        // 1. Arrange
        String email = "14correo_valido.23@gmail.com";

        // 2. Act
        Optional<Email> validEmail = Email.validate(email, this.notification);

        // 3. Assert
        assertTrue(validEmail.isPresent());
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenEmailIsNull(){
        // 1. Arrange
        String email = null;

        // 2. Act
        Optional<Email> invalidEmail = Email.validate(email, this.notification);

        // 3. Assert
        assertTrue(invalidEmail.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenEmailIsBlank(){
        // 1. Arrange
        String email = "";

        // 2. Act
        Optional<Email> invalidEmail = Email.validate(email, this.notification);

        // 3. Assert
        assertTrue(invalidEmail.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenEmailSizeLimitIsExceeded(){
        // 1. Arrange
        String email = "texto-de-relleno-que-apoye-para-hacer-mas-grande-el-supuesto-email-y-alcanzar-el-limte-este_es.correo-de-prueba-que.exceda-el-limite-establecido-que-debe-ser-mas-de.255_caracteres-para-validar-que-la_validacion-sea-funcional-para.el-test-unitario@servidordeprueba.com";

        // 2. Act
        Optional<Email> invalidEmail = Email.validate(email, this.notification);

        // 3. Assert
        assertTrue(invalidEmail.isEmpty());
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenEmailFormatIsInvalid(){
        // 1. Arrange
        String email = "correo&conFormatoInvalido@yahoocom";

        // 2. Act
        Optional<Email> invalidEmail = Email.validate(email, this.notification);

        // 3. Assert
        assertTrue(invalidEmail.isEmpty());
        assertTrue(this.notification.hasErrors());
    }
}