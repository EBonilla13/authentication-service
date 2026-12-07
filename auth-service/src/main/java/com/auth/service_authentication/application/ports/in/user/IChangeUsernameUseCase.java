package com.auth.service_authentication.application.ports.in.user;

import com.auth.service_authentication.application.dtos.in.user.ChangeUsernameDtoIn;

import java.util.UUID;

public interface IChangeUsernameUseCase {
    void execute(UUID id, ChangeUsernameDtoIn dto);
}
