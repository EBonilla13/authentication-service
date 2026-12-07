package com.auth.service_authentication.application.usecases.permission;

import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.application.ports.in.permission.IFindPermissionByIdUseCase;
import com.auth.service_authentication.application.ports.out.PermissionReadRepositoryOut;
import com.auth.service_authentication.application.service.IdService;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;

public class FindPermissionByIdUseCase implements IFindPermissionByIdUseCase {

    private final PermissionReadRepositoryOut permissionReadRepositoryOut;
    private final IdService idService;

    public FindPermissionByIdUseCase(PermissionReadRepositoryOut permissionReadRepositoryOut, IdService idService) {
        this.permissionReadRepositoryOut = permissionReadRepositoryOut;
        this.idService = idService;
    }

    @Override
    public PermissionDtoOut execute(Integer id) {

        this.idService.validation(id);

        return this.permissionReadRepositoryOut.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found"));
    }
}
