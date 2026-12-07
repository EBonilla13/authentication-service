package com.auth.service_authentication.application.ports.in.rol;

import com.auth.service_authentication.application.dtos.in.rol.CommandRolDtoIn;
import com.auth.service_authentication.application.dtos.out.RolDtoOut;

public interface ICreateRolUseCase {

    RolDtoOut execute(CommandRolDtoIn dtoIn);

}
