package com.auth.service_authentication.application.usecases.user;

import com.auth.service_authentication.application.dtos.in.user.CreateUserDtoIn;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.application.mappers.UserMapper;
import com.auth.service_authentication.application.ports.in.user.ICreateUserUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.BusinessLogicException;
import com.auth.service_authentication.domain.exceptions.DuplicateValueException;
import com.auth.service_authentication.domain.model.UserModel;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.ports.outbound.UserRepositoryOut;

public class CreateUserUseCase implements ICreateUserUseCase {

    private final UserRepositoryOut userRepositoryOut;
    private final NotificationService notificationService;

    public CreateUserUseCase(UserRepositoryOut userRepositoryOut, NotificationService notificationService) {
        this.userRepositoryOut = userRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public UserDtoOut execute(CreateUserDtoIn dto) {

        Notification notification = new Notification();

        UserModel validUser = UserMapper.toUserModel(dto, notification);

        this.notificationService.validation(notification);

        if (userRepositoryOut.existsByEmail(validUser.getEmail()))
            throw new DuplicateValueException("Email already exists");
        else if (userRepositoryOut.existsByUsername(validUser.getUsername()))
            throw new DuplicateValueException("Username already exists");

        UserModel userSaved = userRepositoryOut.save(validUser);

        return UserMapper.toUserResponse(userSaved);
    }
}
