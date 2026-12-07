package com.auth.service_authentication.application.ports.in.rol;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.RolDtoOut;

public interface IGetRolesUseCase {
    PagedDtoOut<RolDtoOut> execute(PageDtoIn pageDtoIn);
}
