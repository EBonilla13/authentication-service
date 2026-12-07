package com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers;

import com.auth.service_authentication.application.dtos.out.RefreshTokenDtoOut;
import com.auth.service_authentication.domain.model.RefreshTokenModel;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.RefreshToken;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.User;
import org.springframework.stereotype.Component;

@Component
public class RefreshTokenMapperInf {

    public RefreshTokenMapperInf(){}

    public RefreshToken toEntity(RefreshTokenModel refreshTokenModel, String encodedToken, User user){
        return new RefreshToken(
                refreshTokenModel.getId(),
                encodedToken,
                refreshTokenModel.getExpirationDate(),
                refreshTokenModel.getRevoked(),
                user
        );
    }

    public RefreshTokenModel toModel(RefreshToken refreshToken){
        return RefreshTokenModel.restore(
                refreshToken.getId(),
                refreshToken.getUser().getId(),
                refreshToken.getTokenHash(),
                refreshToken.getExpirationDate(),
                refreshToken.getIsRevoked()
        );
    }

    public RefreshTokenDtoOut toResponse(RefreshToken refreshToken){
        return new RefreshTokenDtoOut(
                refreshToken.getId(),
                refreshToken.getUser().getId(),
                refreshToken.getTokenHash(),
                refreshToken.getExpirationDate(),
                refreshToken.getIsRevoked(),
                refreshToken.getCreatedAt(),
                refreshToken.getUpdatedAt()
        );
    }
}
