package com.auth.service_authentication.application.ports.out;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;

import java.util.Optional;

public interface PermissionReadRepositoryOut {
    Optional<PermissionDtoOut> findById(Integer id);
    Optional<PermissionDtoOut> findByName(String name);
    PagedDtoOut<PermissionDtoOut> permissions(PageDtoIn pageDtoIn);
}
