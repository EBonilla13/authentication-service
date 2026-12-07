package com.auth.service_authentication.application.ports.out;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.RolDtoOut;

import java.util.Optional;

public interface RolReadRepositoryOut {

    Optional<RolDtoOut> findById(Integer id);
    Optional<RolDtoOut> findByName(String name);
    PagedDtoOut<RolDtoOut> roles(PageDtoIn pageDtoIn);

}
