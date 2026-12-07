package com.auth.service_authentication.application.usecases.user;

import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.application.ports.in.user.IFindByIdUseCase;
import com.auth.service_authentication.application.ports.out.UserReadRepositoryOut;
import com.auth.service_authentication.application.service.IdService;
import com.auth.service_authentication.domain.exceptions.IdNullException;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;

import java.util.UUID;

public class FindByIdUseCase implements IFindByIdUseCase {

    private final UserReadRepositoryOut userReadRepositoryOut;
    private final IdService idService;

    public FindByIdUseCase(UserReadRepositoryOut userReadRepositoryOut, IdService idService) {
        this.userReadRepositoryOut = userReadRepositoryOut;
        this.idService = idService;
    }

    @Override
    public UserDtoOut execute(UUID id) {

        idService.validation(id);

        return userReadRepositoryOut.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
