package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RolModelTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldRestoreRolModelFromDatabase(){
        // 1. Arrange
        Integer id = 356;
        String name = "admin";

        // 2. Act
        RolModel restoreRolModel = RolModel.restore(id, name);

        // 3. Assert
        assertNotNull(restoreRolModel);
    }

    @Test
    void shouldCreateValidRolModel(){
        // 1. Arrange
        Integer id = 2432;
        String name = "guest";

        // 2. Act
        RolModel validRolModel = RolModel.validate(id, name, this.notification);

        // 3. Assert
        assertNotNull(validRolModel);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddValidationErrorsWhenCreateValidRolModel(){
        // 1. Arrange
        Integer id = -23;
        String name = " ";

        // 2. Act
        RolModel validRolModel = RolModel.validate(id, name, this.notification);

        // 3. Assert
        assertNull(validRolModel);
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidName(){
        // 1. Arrange
        String name = "valid rol";

        // 2. Act
        String validRolName = RolModel.validName(name, this.notification);

        // 3. Assert
        assertNotNull(validRolName);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddValidationErrorsWhenValidName(){
        // 1. Arrange
        String name = "este es un rol que debe ser invalido porque excede la longitud maxima permitida";

        // 2. Act
        String invalidRolName = RolModel.validName(name, notification);

        // 3. Assert
        assertNull(invalidRolName);
        assertTrue(this.notification.hasErrors());
    }
}