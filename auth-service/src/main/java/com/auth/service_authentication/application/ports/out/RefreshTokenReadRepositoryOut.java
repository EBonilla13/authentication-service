package com.auth.service_authentication.application.ports.out;

import com.auth.service_authentication.application.dtos.out.RefreshTokenDtoOut;

import java.util.UUID;

public interface RefreshTokenReadRepositoryOut {

    RefreshTokenDtoOut findByUserId(UUID userId);

}
