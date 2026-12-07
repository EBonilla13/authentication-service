package com.auth.service_authentication.application.usecases.rol;

import com.auth.service_authentication.application.dtos.in.rol.CommandRolDtoIn;
import com.auth.service_authentication.application.dtos.out.RolDtoOut;
import com.auth.service_authentication.application.mappers.RolMapper;
import com.auth.service_authentication.application.ports.in.rol.ICreateRolUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.RolModel;
import com.auth.service_authentication.domain.ports.outbound.RolRepositoryOut;

public class CreateRolUseCase implements ICreateRolUseCase {

    private final RolRepositoryOut rolRepositoryOut;
    private final NotificationService notificationService;

    public CreateRolUseCase(RolRepositoryOut rolRepositoryOut, NotificationService notificationService) {
        this.rolRepositoryOut = rolRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public RolDtoOut execute(CommandRolDtoIn dtoIn) {

        Notification notification = new Notification();

        RolModel validRolModel = RolMapper.toRolModel(dtoIn, notification);

        this.notificationService.validation(notification);

        RolModel savedRolModel = this.rolRepositoryOut.save(validRolModel);

        return RolMapper.toRolDtoOut(savedRolModel);
    }
}
