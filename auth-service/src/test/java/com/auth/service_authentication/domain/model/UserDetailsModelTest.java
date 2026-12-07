package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserDetailsModelTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldRestoreUserModelFromDataBase(){
        // 1. Arrange
        UUID userId = UUID.randomUUID();
        String name = "jose espinoza", lastName = "ochoa hernandez";
        Short age = 23;
        Boolean isActive = true;

        // 2. Act
        UserDetailsModel restoreUserDetails = UserDetailsModel.restore(userId, name, lastName, age, isActive);

        // 3. Assert
        assertNotNull(restoreUserDetails);
    }

    @Test
    void shouldCreateValidUserDetailsModel(){
        // 1. Arrange
        UUID userId = UUID.randomUUID();
        String name = "mariano arturo", lastName = "smith ponce";
        Short age = 43;

        // 2. Act
        UserDetailsModel validUserDetails = UserDetailsModel.create(userId, name, lastName, age, this.notification);

        // 3. Assert
        assertNotNull(validUserDetails);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidationErrorsWhenCreateUserDetailsModel(){
        // 1. Arrange
        UUID userId = null;
        String name = "mariano arturo", lastName = "smith ponce";
        Short age = 16;

        // 2. Act
        UserDetailsModel invalidUserDetails = UserDetailsModel.create(userId, name, lastName, age, this.notification);

        // 3. Assert
        assertNull(invalidUserDetails);
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidCompleteName(){
        // 1. Arrange
        String name = "ana maria", lasName = "hernandez";

        // 2. Act
        Map<String, String> validCompleteName = UserDetailsModel.validateCompleteName(name, lasName, this.notification);

        // 3. Assert
        assertNotNull(validCompleteName);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErroWhenCompleteNameIsInvalid(){
        // 1. Arrange
        String name = "", lasName = "hernandez";

        // 2. Act
        Map<String, String> validCompleteName = UserDetailsModel.validateCompleteName(name, lasName, this.notification);

        // 3. Assert
        assertNull(validCompleteName);
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidAge(){
        // 1. Arrange
        Short age = 25;

        // 2. Act
        Short validAge = UserDetailsModel.validAge(age, this.notification);

        // 3. Assert
        assertNotNull(validAge);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenAgeIdInvalid(){
        // 1. Arrange
        Short age = 10;

        // 2. Act
        Short validAge = UserDetailsModel.validAge(age, this.notification);

        // 3. Assert
        assertNull(validAge);
        assertTrue(this.notification.hasErrors());
    }
}