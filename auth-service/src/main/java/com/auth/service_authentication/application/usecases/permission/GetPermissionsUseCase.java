package com.auth.service_authentication.application.usecases.permission;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.application.ports.in.permission.IGetPermissionsUseCase;
import com.auth.service_authentication.application.ports.out.PermissionReadRepositoryOut;

public class GetPermissionsUseCase implements IGetPermissionsUseCase {

    private final PermissionReadRepositoryOut permissionReadRepositoryOut;

    public GetPermissionsUseCase(PermissionReadRepositoryOut permissionReadRepositoryOut) {
        this.permissionReadRepositoryOut = permissionReadRepositoryOut;
    }

    @Override
    public PagedDtoOut<PermissionDtoOut> permissions(PageDtoIn pageDtoIn) {
        return this.permissionReadRepositoryOut.permissions(pageDtoIn);
    }
}
