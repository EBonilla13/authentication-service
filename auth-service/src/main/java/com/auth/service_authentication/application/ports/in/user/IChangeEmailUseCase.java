package com.auth.service_authentication.application.ports.in.user;

import com.auth.service_authentication.application.dtos.in.user.ChangeEmailDtoIn;

import java.util.UUID;

public interface IChangeEmailUseCase {
    void execute(UUID id, ChangeEmailDtoIn dto);
}
