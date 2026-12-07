package com.auth.service_authentication.application.ports.out;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;

import java.util.Optional;
import java.util.UUID;

public interface UserReadRepositoryOut {

    Optional<UserDtoOut> findById(UUID id);
    PagedDtoOut<UserDtoOut> users(PageDtoIn pageDtoIn);
    PagedDtoOut<UserDtoOut> usersByActive(Boolean active, PageDtoIn pageDtoIn); //P

}
