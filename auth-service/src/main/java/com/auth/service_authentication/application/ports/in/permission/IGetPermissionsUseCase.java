package com.auth.service_authentication.application.ports.in.permission;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;

public interface IGetPermissionsUseCase {
    PagedDtoOut<PermissionDtoOut> permissions(PageDtoIn pageDtoIn);
}
