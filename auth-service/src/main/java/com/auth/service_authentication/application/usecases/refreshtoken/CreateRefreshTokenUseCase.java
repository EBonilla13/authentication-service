package com.auth.service_authentication.application.usecases.refreshtoken;

import com.auth.service_authentication.application.dtos.in.refreshtoken.CreateRefreshTokenDtoIn;
import com.auth.service_authentication.application.mappers.RefreshTokenMapper;
import com.auth.service_authentication.application.ports.in.refreshtoken.ICreateRefreshTokenUseCase;
import com.auth.service_authentication.application.service.IdService;
import com.auth.service_authentication.domain.exceptions.BusinessLogicException;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.RefreshTokenModel;
import com.auth.service_authentication.domain.ports.outbound.RefreshTokenRepositoryOut;


public class CreateRefreshTokenUseCase implements ICreateRefreshTokenUseCase {

    private final RefreshTokenRepositoryOut refreshTokenRepositoryOut;
    private final IdService idService;

    public CreateRefreshTokenUseCase(RefreshTokenRepositoryOut refreshTokenRepositoryOut, IdService idService) {
        this.refreshTokenRepositoryOut = refreshTokenRepositoryOut;
        this.idService = idService;
    }

    @Override
    public String execute(CreateRefreshTokenDtoIn createRefreshTokenDtoIn) {
        this.idService.validation(createRefreshTokenDtoIn.getUserId());

        Notification notification =  new Notification();

        RefreshTokenModel refreshTokenModel = RefreshTokenMapper.toRefreshTokenModel(createRefreshTokenDtoIn, notification);

        if (notification.hasErrors())
            throw new BusinessLogicException(notification.getBusinessLogicErrors());

        return this.refreshTokenRepositoryOut.save(refreshTokenModel);
    }
}
