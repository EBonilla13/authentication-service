package com.auth.service_authentication.application.ports.in.user;

import com.auth.service_authentication.application.dtos.out.UserDtoOut;

import java.util.UUID;

public interface IFindByIdUseCase {
    UserDtoOut execute(UUID id);
}
