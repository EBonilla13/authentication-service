package com.auth.service_authentication.application.usecases.user;

import com.auth.service_authentication.application.dtos.in.user.ChangeUsernameDtoIn;
import com.auth.service_authentication.application.ports.in.user.IChangeUsernameUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.*;
import com.auth.service_authentication.domain.model.UserModel;
import com.auth.service_authentication.domain.ports.outbound.UserRepositoryOut;

import java.util.UUID;

public class ChangeUsernameUseCase implements IChangeUsernameUseCase {

    private final UserRepositoryOut userRepositoryOut;
    private final NotificationService notificationService;

    public ChangeUsernameUseCase(UserRepositoryOut userRepositoryOut, NotificationService notificationService) {
        this.userRepositoryOut = userRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public void execute(UUID id, ChangeUsernameDtoIn dto) {

        Notification notification = new Notification();

        String usernameValid = UserModel.validUsername(dto.getUsername(), notification);

        this.notificationService.validation(notification);

        userRepositoryOut.changeUsername(id, usernameValid);
    }
}
