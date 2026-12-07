package com.auth.service_authentication.application.usecases.userdetails;

import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;
import com.auth.service_authentication.application.ports.in.userdetails.IFindUserDetailsByUUIDUseCase;
import com.auth.service_authentication.application.ports.out.UserDetailsReadRepositoryOut;
import com.auth.service_authentication.application.service.IdService;

import java.util.UUID;

public class FindUserDetailsByUUIDUseCase implements IFindUserDetailsByUUIDUseCase {

    private final UserDetailsReadRepositoryOut userDetailsReadRepositoryOut;
    private final IdService idService;

    public FindUserDetailsByUUIDUseCase(UserDetailsReadRepositoryOut userDetailsReadRepositoryOut,
                                        IdService idService) {
        this.userDetailsReadRepositoryOut = userDetailsReadRepositoryOut;
        this.idService = idService;
    }

    @Override
    public UserDetailsDtoOut execute(UUID id) {

        this.idService.validation(id);

        return this.userDetailsReadRepositoryOut.findByUUID(id);
    }
}
