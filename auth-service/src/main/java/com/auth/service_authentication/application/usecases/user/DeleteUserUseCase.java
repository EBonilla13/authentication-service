package com.auth.service_authentication.application.usecases.user;

import com.auth.service_authentication.application.ports.in.user.IDeleteUserUseCase;
import com.auth.service_authentication.domain.ports.outbound.UserRepositoryOut;

import java.util.UUID;

public class DeleteUserUseCase implements IDeleteUserUseCase {

    private final UserRepositoryOut userRepositoryOut;

    public DeleteUserUseCase(UserRepositoryOut userRepositoryOut) {
        this.userRepositoryOut = userRepositoryOut;
    }

    @Override
    public void execute(UUID id) {
        userRepositoryOut.softDelete(id);
    }
}
