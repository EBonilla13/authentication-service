package com.auth.service_authentication.application.ports.in.user;

import java.util.UUID;

public interface IDeleteUserUseCase {
    void execute(UUID id);
}
