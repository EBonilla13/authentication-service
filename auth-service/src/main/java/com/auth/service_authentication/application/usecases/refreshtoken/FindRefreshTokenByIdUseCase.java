package com.auth.service_authentication.application.usecases.refreshtoken;

import com.auth.service_authentication.application.dtos.out.RefreshTokenDtoOut;
import com.auth.service_authentication.application.ports.in.refreshtoken.IFindRefreshTokenByUserIdUseCase;
import com.auth.service_authentication.application.ports.out.RefreshTokenReadRepositoryOut;
import com.auth.service_authentication.application.service.IdService;

import java.util.UUID;

public class FindRefreshTokenByIdUseCase implements IFindRefreshTokenByUserIdUseCase {

    private final RefreshTokenReadRepositoryOut refreshTokenReadRepositoryOut;
    private final IdService idService;

    public FindRefreshTokenByIdUseCase(RefreshTokenReadRepositoryOut refreshTokenReadRepositoryOut,
                                       IdService idService) {
        this.refreshTokenReadRepositoryOut = refreshTokenReadRepositoryOut;
        this.idService = idService;
    }

    @Override
    public RefreshTokenDtoOut execute(UUID userId) {

        this.idService.validation(userId);

        return this.refreshTokenReadRepositoryOut.findByUserId(userId);
    }
}
