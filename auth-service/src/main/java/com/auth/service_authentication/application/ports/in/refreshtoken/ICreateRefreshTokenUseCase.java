package com.auth.service_authentication.application.ports.in.refreshtoken;


import com.auth.service_authentication.application.dtos.in.refreshtoken.CreateRefreshTokenDtoIn;

import java.util.UUID;

public interface ICreateRefreshTokenUseCase {
    String execute(CreateRefreshTokenDtoIn createRefreshTokenDtoIn);
}
