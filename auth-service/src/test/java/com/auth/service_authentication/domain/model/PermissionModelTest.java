package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PermissionModelTest {

    private Notification notification;

    @BeforeEach
    void setUp() {
        this.notification = new Notification();
    }

    @Test
    void shouldRestorePermissionModel(){
        // 1. Arrange
        Integer id = 342;
        String name = "write";

        // 2. Act
        PermissionModel restorePermission = PermissionModel.restore(id, name);

        // 3. Assert
        assertNotNull(restorePermission);
        System.out.println(restorePermission);
    }

    @Test
    void shouldCreateValidPermissionModel(){
        // 1. Arrange
        Integer id = 13;
        String name = "read";

        // 2. Act
        PermissionModel validPermission = PermissionModel.validate(id, name, this.notification);

        // 3. Assert
        assertNotNull(validPermission);
        assertFalse(this.notification.hasErrors());
        System.out.println(validPermission);
    }

    @Test
    void shouldAddErrorsWhenCreateValidPermissionModel(){
        // 1. Arrange
        Integer id = -12;
        String name = null;

        // 2. Act
        PermissionModel validPermission = PermissionModel.validate(id, name, this.notification);

        // 3. Assert
        assertNull(validPermission);
        assertTrue(this.notification.hasErrors());
        System.out.println(this.notification.getBusinessLogicErrors());
    }
}