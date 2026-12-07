package com.auth.service_authentication.application.usecases.rol;

import com.auth.service_authentication.application.dtos.out.RolDtoOut;
import com.auth.service_authentication.application.ports.in.rol.IFindRolByNameUseCase;
import com.auth.service_authentication.application.ports.out.RolReadRepositoryOut;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;
import com.auth.service_authentication.domain.model.RolModel;

public class FindRolByNameUseCase implements IFindRolByNameUseCase {

    private final RolReadRepositoryOut rolReadRepositoryOut;
    private final NotificationService notificationService;

    public FindRolByNameUseCase(RolReadRepositoryOut rolReadRepositoryOut, NotificationService notificationService) {
        this.rolReadRepositoryOut = rolReadRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public RolDtoOut execute(String name) {

        Notification notification = new Notification();

        String validName = RolModel.validName(name, notification);

        this.notificationService.validation(notification);

        return this.rolReadRepositoryOut.findByName(validName)
                .orElseThrow(() -> new ResourceNotFoundException("Rol not found"));
    }
}
