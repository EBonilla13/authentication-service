package com.auth.service_authentication.application.ports.in.permission;

import com.auth.service_authentication.application.dtos.in.permission.CommandPermissionDtoIn;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;

public interface ICreatePermissionUseCase {
    PermissionDtoOut execute(CommandPermissionDtoIn dtoIn);
}
