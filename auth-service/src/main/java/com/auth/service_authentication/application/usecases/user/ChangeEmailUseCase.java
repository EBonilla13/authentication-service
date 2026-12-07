package com.auth.service_authentication.application.usecases.user;

import com.auth.service_authentication.application.dtos.in.user.ChangeEmailDtoIn;
import com.auth.service_authentication.application.ports.in.user.IChangeEmailUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.BusinessLogicException;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.UserModel;
import com.auth.service_authentication.domain.ports.outbound.UserRepositoryOut;

import java.util.UUID;

public class ChangeEmailUseCase implements IChangeEmailUseCase {

    private final UserRepositoryOut userRepositoryOut;
    private final NotificationService notificationService;

    public ChangeEmailUseCase(UserRepositoryOut userRepositoryOut, NotificationService notificationService) {
        this.userRepositoryOut = userRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public void execute(UUID id, ChangeEmailDtoIn dto) {

        Notification notification = new Notification();

        String emailValid = UserModel.validEmail(dto.getEmail(), notification);

        this.notificationService.validation(notification);

        userRepositoryOut.changeEmail(id, emailValid);
    }
}
