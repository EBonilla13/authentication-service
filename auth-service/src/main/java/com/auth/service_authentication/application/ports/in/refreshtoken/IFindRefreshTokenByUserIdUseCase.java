package com.auth.service_authentication.application.ports.in.refreshtoken;

import com.auth.service_authentication.application.dtos.out.RefreshTokenDtoOut;

import java.util.UUID;

public interface IFindRefreshTokenByUserIdUseCase {
    RefreshTokenDtoOut execute(UUID userId);
}
