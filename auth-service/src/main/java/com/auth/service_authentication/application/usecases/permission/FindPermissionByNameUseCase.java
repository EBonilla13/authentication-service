package com.auth.service_authentication.application.usecases.permission;

import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.application.ports.in.permission.IFindPermissionByNameUseCase;
import com.auth.service_authentication.application.ports.out.PermissionReadRepositoryOut;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;

public class FindPermissionByNameUseCase implements IFindPermissionByNameUseCase {

    private final PermissionReadRepositoryOut permissionReadRepositoryOut;

    public FindPermissionByNameUseCase(PermissionReadRepositoryOut permissionReadRepositoryOut) {
        this.permissionReadRepositoryOut = permissionReadRepositoryOut;
    }

    @Override
    public PermissionDtoOut execute(String name) {
        return this.permissionReadRepositoryOut.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found"));
    }
}
