package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserModelTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldCreateAUserModelFromDataBase(){
        // 1. Arrange
        UUID id = UUID.randomUUID();
        String email = "correo_valido@yahoo.com", username = "_employee@231";
        Boolean isActive = true;

        // 2. Act
        UserModel restoreUserModel = UserModel.restore(id, email, username, isActive);

        // 3. Assert
        assertNotNull(restoreUserModel);
    }

    @Test
    void shouldCreateValidUserModel(){
        // 1. Arrange
        String username = "_Employee@13", email = "employee_13@gmail.com", password = "@emplo_1";

        // 2. Act
        UserModel validUserModel = UserModel.create(email, username, password, this.notification);

        // 3. Assert
        assertNotNull(validUserModel);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidationErrorsWhenCreateUserModel(){
        // 1. Arrange
        String username = "_Employee@13", email = "employee@gmail.com", password = "@emplo.133";

        // 2. Act
        UserModel invalidUserModel = UserModel.create(email, username, password, this.notification);

        // 3. Assert
        assertNull(invalidUserModel);
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidPassword(){
        // 1. Arrange
        String password = "user-124";

        // 2. Act
        String validPassword = UserModel.validPassword(password, this.notification);

        // 3. Assert
        assertNotNull(validPassword);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenPasswordIsInvalid(){
        // 1. Arrange
        String password = "user12";

        // 2. Act
        String validPassword = UserModel.validPassword(password, this.notification);

        // 3. Assert
        assertNull(validPassword);
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidUsername(){
        // 1. Arrange
        String username = "UserWarehouse_1456";

        // 2. Act
        String validUsername = UserModel.validUsername(username, this.notification);

        // 3. Assert
        assertNotNull(validUsername);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenUsernameIsInvalid(){
        // 1. Arrange
        String username = "!User_1456";

        // 2. Act
        String invalidUsername = UserModel.validUsername(username, this.notification);

        // 3. Assert
        assertNull(invalidUsername);
        assertTrue(this.notification.hasErrors());
    }

    @Test
    void shouldReturnValidEmail(){
        // 1. Arrange
        String email = "_employee.856@gmail.com";

        // 2. Act
        String validEmail = UserModel.validEmail(email, this.notification);

        // 3. Assert
        assertNotNull(validEmail);
        assertFalse(this.notification.hasErrors());
    }

    @Test
    void shouldAddErrorWhenEmailIsInvalid(){
        // 1. Arrange
        String email = " ";

        // 2. Act
        String invalidEmail = UserModel.validEmail(email, this.notification);

        // 3. Assert
        assertNull(invalidEmail);
        assertTrue(this.notification.hasErrors());
    }
}