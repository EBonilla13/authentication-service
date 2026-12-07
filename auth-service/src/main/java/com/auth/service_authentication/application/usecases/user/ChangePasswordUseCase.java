package com.auth.service_authentication.application.usecases.user;

import com.auth.service_authentication.application.dtos.in.user.ChangePasswordDtoIn;
import com.auth.service_authentication.application.ports.in.user.IChangePasswordUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.BusinessLogicException;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.exceptions.SameValueException;
import com.auth.service_authentication.domain.model.UserModel;
import com.auth.service_authentication.domain.ports.outbound.UserRepositoryOut;

import java.util.UUID;

public class ChangePasswordUseCase implements IChangePasswordUseCase {

    private final UserRepositoryOut userRepositoryOut;
    private final NotificationService notificationService;

    public ChangePasswordUseCase(UserRepositoryOut userRepositoryOut, NotificationService notificationService) {
        this.userRepositoryOut = userRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public void execute(UUID id, ChangePasswordDtoIn dto) {

        Notification notification = new Notification();

        String newPassValid = UserModel.validPassword(dto.getNewPassword(), notification);
        String oldPassValid = UserModel.validPassword(dto.getOldPassword(), notification);

        this.notificationService.validation(notification);

        if (oldPassValid.equals(newPassValid))
            throw new SameValueException("Your passwords are the same");

        userRepositoryOut.changePassword(id, oldPassValid, newPassValid);
    }
}
