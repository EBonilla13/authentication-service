package com.auth.service_authentication.application.usecases.permission;

import com.auth.service_authentication.application.dtos.in.permission.CommandPermissionDtoIn;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.application.mappers.PermissionMapper;
import com.auth.service_authentication.application.ports.in.permission.ICreatePermissionUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.BusinessLogicException;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.PermissionModel;
import com.auth.service_authentication.domain.ports.outbound.PermissionRepositoryOut;

public class CreatePermissionUseCase implements ICreatePermissionUseCase {

    private final PermissionRepositoryOut permissionRepositoryOut;
    private final NotificationService notificationService;

    public CreatePermissionUseCase(PermissionRepositoryOut permissionRepositoryOut, NotificationService notificationService) {
        this.permissionRepositoryOut = permissionRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public PermissionDtoOut execute(CommandPermissionDtoIn dtoIn) {

        Notification notification = new Notification();

        PermissionModel validModel = PermissionMapper.toPermissionModel(dtoIn, notification);

        this.notificationService.validation(notification);

        PermissionModel savedPermission = this.permissionRepositoryOut.save(validModel);

        return PermissionMapper.toPermissionDtoOut(savedPermission);
    }
}
