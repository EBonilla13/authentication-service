package com.auth.service_authentication.application.ports.in.rol;

import com.auth.service_authentication.application.dtos.out.RolDtoOut;

public interface IFindRolByNameUseCase {
    RolDtoOut execute(String name);
}