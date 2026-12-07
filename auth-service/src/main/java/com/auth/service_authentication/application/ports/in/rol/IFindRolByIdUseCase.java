package com.auth.service_authentication.application.ports.in.rol;

import com.auth.service_authentication.application.dtos.out.RolDtoOut;

public interface IFindRolByIdUseCase {
    RolDtoOut execute(Integer id);
}
