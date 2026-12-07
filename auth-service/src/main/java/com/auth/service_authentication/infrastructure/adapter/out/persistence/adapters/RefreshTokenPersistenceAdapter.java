package com.auth.service_authentication.infrastructure.adapter.out.persistence.adapters;

import com.auth.service_authentication.application.dtos.out.RefreshTokenDtoOut;
import com.auth.service_authentication.application.ports.out.RefreshTokenReadRepositoryOut;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;
import com.auth.service_authentication.domain.model.RefreshTokenModel;
import com.auth.service_authentication.domain.ports.outbound.RefreshTokenRepositoryOut;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.RefreshToken;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.User;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.RefreshTokenMapperInf;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.repository.RefreshTokenRepositoryJpa;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.repository.UserRepositoryJpa;
import com.auth.service_authentication.infrastructure.adapter.out.security.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
public class RefreshTokenPersistenceAdapter implements RefreshTokenRepositoryOut, RefreshTokenReadRepositoryOut {

    private final RefreshTokenRepositoryJpa refreshTokenRepositoryJpa;
    private final UserRepositoryJpa userRepositoryJpa;
    private final RefreshTokenService refreshTokenService;
    private final RefreshTokenMapperInf mapper;

    @Transactional
    @Override
    public String save(RefreshTokenModel refreshTokenModel) {
        User user = this.userRepositoryJpa.findById(refreshTokenModel.getUserId()).
                orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String simpleToken = this.refreshTokenService.generateSimpleToken();
        String encodedToken = this.refreshTokenService.generateEncodedToken(simpleToken);

        RefreshToken refreshToken = this.mapper.toEntity(refreshTokenModel,encodedToken, user);

        RefreshToken savedRefreshToken = this.refreshTokenRepositoryJpa.save(refreshToken);

        return savedRefreshToken.getTokenHash() != null
                ? encodedToken
                : null;
    }

    @Override
    public String refreshToken(String jwt, String simpleToken) {
        return "";
    }

    @Transactional
    @Override
    public void revoke(String jwtToken) {

        // Implementar metodos de creacion de JWT, validacion para extraer el userId

    }

    @Override
    public RefreshTokenDtoOut findByUserId(UUID userId) {
        return this.refreshTokenRepositoryJpa.findById(userId)
                .map(this.mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found"));
    }
}
