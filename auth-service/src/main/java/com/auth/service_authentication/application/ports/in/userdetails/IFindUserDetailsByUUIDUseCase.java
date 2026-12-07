package com.auth.service_authentication.application.ports.in.userdetails;

import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;

import java.util.UUID;

public interface IFindUserDetailsByUUIDUseCase {
    UserDetailsDtoOut execute(UUID id);
}
