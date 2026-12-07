package com.auth.service_authentication.application.usecases.userdetails;

import com.auth.service_authentication.application.ports.in.userdetails.IChangeAgeUseCase;
import com.auth.service_authentication.application.service.IdService;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.UserDetailsModel;
import com.auth.service_authentication.domain.ports.outbound.UserDetailsRepositoryOut;

import java.util.UUID;

public class ChangeAgeUseCase implements IChangeAgeUseCase{

    private final UserDetailsRepositoryOut userDetailsRepositoryOut;
    private final NotificationService notificationService;
    private final IdService idService;

    public ChangeAgeUseCase(UserDetailsRepositoryOut userDetailsRepositoryOut,
                            NotificationService notificationService,
                            IdService idService) {
        this.userDetailsRepositoryOut = userDetailsRepositoryOut;
        this.notificationService = notificationService;
        this.idService = idService;
    }

    @Override
    public void execute(UUID id, Short age) {

        this.idService.validation(id);

        Notification notification = new Notification();

        Short validAge = UserDetailsModel.validAge(age, notification);

        this.notificationService.validation(notification);

        this.userDetailsRepositoryOut.changeAge(id, validAge);
    }
}
