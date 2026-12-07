package com.auth.service_authentication.application.ports.in.user;

import com.auth.service_authentication.application.dtos.in.user.ChangePasswordDtoIn;

import java.util.UUID;

public interface IChangePasswordUseCase {
    void execute(UUID id, ChangePasswordDtoIn dto);
}
