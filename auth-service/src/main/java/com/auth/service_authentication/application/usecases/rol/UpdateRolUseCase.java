package com.auth.service_authentication.application.usecases.rol;

import com.auth.service_authentication.application.mappers.RolMapper;
import com.auth.service_authentication.application.ports.in.rol.IUpdateRolUseCase;
import com.auth.service_authentication.application.service.IdService;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.RolModel;
import com.auth.service_authentication.domain.ports.outbound.RolRepositoryOut;

public class UpdateRolUseCase implements IUpdateRolUseCase {

    private final RolRepositoryOut rolRepositoryOut;
    private final IdService idService;
    private final NotificationService notificationService;

    public UpdateRolUseCase(RolRepositoryOut rolRepositoryOut, IdService idService,
                            NotificationService notificationService) {
        this.rolRepositoryOut = rolRepositoryOut;
        this.idService = idService;
        this.notificationService = notificationService;
    }

    @Override
    public void execute(Integer id, String name) {

        this.idService.validation(id);

        Notification notification = new Notification();

        RolModel validRol = RolMapper.toRolModel(id, name, notification);

        this.notificationService.validation(notification);

        this.rolRepositoryOut.update(validRol.getId(), validRol.getName());
    }
}
