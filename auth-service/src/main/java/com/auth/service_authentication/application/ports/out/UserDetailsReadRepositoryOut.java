package com.auth.service_authentication.application.ports.out;

import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;

import java.util.UUID;

public interface UserDetailsReadRepositoryOut {

    UserDetailsDtoOut findByUUID(UUID id);
}
