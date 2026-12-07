package com.auth.service_authentication.application.ports.in.userdetails;

import com.auth.service_authentication.application.dtos.in.userdetails.ChangeNamesDtoIn;

import java.util.UUID;

public interface IChangeCompleteNameUseCase {
    void execute(UUID id, ChangeNamesDtoIn changeNamesDtoIn);
}
