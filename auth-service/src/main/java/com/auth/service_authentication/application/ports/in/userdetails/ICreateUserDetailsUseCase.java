package com.auth.service_authentication.application.ports.in.userdetails;

import com.auth.service_authentication.application.dtos.in.userdetails.CreateUserDetailsDtoIn;
import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;

public interface ICreateUserDetailsUseCase {
    UserDetailsDtoOut execute(CreateUserDetailsDtoIn dtoIn);
}
