package com.auth.service_authentication.application.usecases.rol;

import com.auth.service_authentication.application.dtos.out.RolDtoOut;
import com.auth.service_authentication.application.ports.in.rol.IFindRolByIdUseCase;
import com.auth.service_authentication.application.ports.out.RolReadRepositoryOut;
import com.auth.service_authentication.application.service.IdService;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;

public class FindRolByIdUseCase implements IFindRolByIdUseCase {

    private final RolReadRepositoryOut rolReadRepositoryOut;
    private final IdService idService;

    public FindRolByIdUseCase(RolReadRepositoryOut rolReadRepositoryOut, IdService idService) {
        this.rolReadRepositoryOut = rolReadRepositoryOut;
        this.idService = idService;
    }

    @Override
    public RolDtoOut execute(Integer id) {

        this.idService.validation(id);

        return this.rolReadRepositoryOut.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rol not found"));
    }
}
