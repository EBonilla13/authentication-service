package com.auth.service_authentication.infrastructure.adapter.in.rest.mappers;

import com.auth.service_authentication.application.dtos.in.user.ChangeEmailDtoIn;
import com.auth.service_authentication.application.dtos.in.user.ChangePasswordDtoIn;
import com.auth.service_authentication.application.dtos.in.user.ChangeUsernameDtoIn;
import com.auth.service_authentication.application.dtos.in.user.CreateUserDtoIn;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangeEmailRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangePasswordRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangeUsernameRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.CreateUserRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.UserResponse;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
public class UserMapperRest {

    public CreateUserDtoIn createUserDtoIn(CreateUserRequest request){
        return new CreateUserDtoIn(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );
    }

    public UserResponse toUserResponse(UserDtoOut userDtoOut){
        return new UserResponse(
                userDtoOut.getId(),
                userDtoOut.getUsername(),
                userDtoOut.getEmail(),
                userDtoOut.getActive(),
                userDtoOut.getCreatedAt(),
                userDtoOut.getUpdatedAt()
        );
    }

    public ChangeEmailDtoIn changeEmailDtoIn(ChangeEmailRequest request){
        return new ChangeEmailDtoIn(
                request.getEmail()
        );
    }

    public ChangeUsernameDtoIn changeUsernameDtoIn(ChangeUsernameRequest request){
        return new ChangeUsernameDtoIn(
                request.getUsername()
        );
    }

    public ChangePasswordDtoIn changePasswordDtoIn(ChangePasswordRequest request){
        return new ChangePasswordDtoIn(
                request.getOldPassword(),
                request.getNewPassword()
        );
    }
}
