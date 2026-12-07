package com.auth.service_authentication.application.mappers;

import com.auth.service_authentication.application.dtos.in.user.CreateUserDtoIn;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.domain.model.UserModel;
import com.auth.service_authentication.domain.exceptions.Notification;

public class UserMapper {

    public static UserModel toUserModel(CreateUserDtoIn dto, Notification notification){
        return UserModel.create(
                dto.getEmail(),
                dto.getUsername(),
                dto.getPassword(),
                notification
        );
    }

    public static UserDtoOut toUserResponse(UserModel userModel){
        return new UserDtoOut(
                userModel.getId(),
                userModel.getUsername(),
                userModel.getEmail(),
                userModel.getActive(),
                null,
                null
        );
    }
}
