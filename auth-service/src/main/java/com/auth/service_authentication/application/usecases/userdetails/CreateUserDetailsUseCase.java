package com.auth.service_authentication.application.usecases.userdetails;

import com.auth.service_authentication.application.dtos.in.userdetails.CreateUserDetailsDtoIn;
import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;
import com.auth.service_authentication.application.mappers.UserDetailsMapper;
import com.auth.service_authentication.application.ports.in.userdetails.ICreateUserDetailsUseCase;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.UserDetailsModel;
import com.auth.service_authentication.domain.ports.outbound.UserDetailsRepositoryOut;

public class CreateUserDetailsUseCase implements ICreateUserDetailsUseCase {

    private final UserDetailsRepositoryOut userDetailsRepositoryOut;
    private final NotificationService notificationService;

    public CreateUserDetailsUseCase(UserDetailsRepositoryOut userDetailsRepositoryOut,
                                    NotificationService notificationService) {
        this.userDetailsRepositoryOut = userDetailsRepositoryOut;
        this.notificationService = notificationService;
    }

    @Override
    public UserDetailsDtoOut execute(CreateUserDetailsDtoIn dtoIn) {

        Notification notification = new Notification();

        UserDetailsModel validModel = UserDetailsMapper.toUserDetailsModel( dtoIn, notification);

        this.notificationService.validation(notification);

        UserDetailsModel savedUserDetails = this.userDetailsRepositoryOut.save(validModel);

        return UserDetailsMapper.userDetailsDtoOut(savedUserDetails);
    }
}
