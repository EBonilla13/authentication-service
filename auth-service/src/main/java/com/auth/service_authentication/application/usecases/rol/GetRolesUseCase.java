package com.auth.service_authentication.application.usecases.rol;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.RolDtoOut;
import com.auth.service_authentication.application.ports.in.rol.IGetRolesUseCase;
import com.auth.service_authentication.application.ports.out.RolReadRepositoryOut;

public class GetRolesUseCase implements IGetRolesUseCase {

    private final RolReadRepositoryOut rolReadRepositoryOut;

    public GetRolesUseCase(RolReadRepositoryOut rolReadRepositoryOut) {
        this.rolReadRepositoryOut = rolReadRepositoryOut;
    }

    @Override
    public PagedDtoOut<RolDtoOut> execute(PageDtoIn pageDtoIn) {
        return this.rolReadRepositoryOut.roles(pageDtoIn);
    }
}
