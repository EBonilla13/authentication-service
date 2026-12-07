package com.auth.service_authentication.application.mappers;

import com.auth.service_authentication.application.dtos.in.refreshtoken.CreateRefreshTokenDtoIn;
import com.auth.service_authentication.application.dtos.out.RefreshTokenDtoOut;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.RefreshTokenModel;

public class RefreshTokenMapper {

    public static RefreshTokenModel toRefreshTokenModel(CreateRefreshTokenDtoIn dtoIn, Notification notification){
        return RefreshTokenModel.create(
                dtoIn.getUserId(),
                notification);
    }
    public static RefreshTokenDtoOut toRefreshTokenDtoOut(RefreshTokenModel model){
        return new RefreshTokenDtoOut(
                model.getId(),
                model.getUserId(),
                model.getTokenHash(),
                model.getExpirationDate(),
                model.getRevoked(),
                null,
                null);
    }
}

