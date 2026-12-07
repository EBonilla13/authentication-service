package com.auth.service_authentication.application.usecases.permission;

import com.auth.service_authentication.application.dtos.in.permission.CommandPermissionDtoIn;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.application.mappers.PermissionMapper;
import com.auth.service_authentication.application.ports.in.permission.IUpdatePermissionUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.PermissionModel;
import com.auth.service_authentication.domain.ports.outbound.PermissionRepositoryOut;

public class UpdatePermissionUseCase implements IUpdatePermissionUseCase {

    private final PermissionRepositoryOut permissionRepositoryOut;
    private final NotificationService notificationService;

    public UpdatePermissionUseCase(PermissionRepositoryOut permissionRepositoryOut, NotificationService notificationService) {
        this.permissionRepositoryOut = permissionRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public void execute(Integer id, CommandPermissionDtoIn dtoIn) {

        Notification notification = new Notification();

        PermissionModel validModel = PermissionMapper.toPermissionModel(id, dtoIn, notification);

        this.notificationService.validation(notification);

        this.permissionRepositoryOut.update(validModel.getId(), validModel.getName());
    }
}
