package com.auth.service_authentication.application.ports.in.permission;

import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;

public interface IFindPermissionByIdUseCase {
    PermissionDtoOut execute(Integer id);
}
