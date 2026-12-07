package com.auth.service_authentication.application.mappers;

import com.auth.service_authentication.application.dtos.in.userdetails.CreateUserDetailsDtoIn;
import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.UserDetailsModel;

public class UserDetailsMapper {

    public static UserDetailsModel toUserDetailsModel(CreateUserDetailsDtoIn dtoIn, Notification notification){
        return UserDetailsModel.create(
                null,
                dtoIn.getName(),
                dtoIn.getLastName(),
                dtoIn.getAge(),
                notification
        );
    }

    public static UserDetailsDtoOut userDetailsDtoOut(UserDetailsModel model){
        return new UserDetailsDtoOut(
                model.getUserId(),
                model.getUserName(),
                model.getUserName(),
                model.getAge(),
                model.getActive(),
                null,
                null
        );
    }
}
