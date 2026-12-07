package com.auth.service_authentication.application.ports.in.user;

import com.auth.service_authentication.application.dtos.in.user.CreateUserDtoIn;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;

public interface ICreateUserUseCase {
    UserDtoOut execute(CreateUserDtoIn dto);
}
