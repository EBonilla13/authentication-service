package com.auth.service_authentication.domain.ports.outbound;

import com.auth.service_authentication.domain.model.UserModel;

import java.util.UUID;

public interface UserRepositoryOut {

    UserModel save(UserModel userModel);
    void changeUsername(UUID id, String username);
    void changeEmail(UUID id, String email);
    void changePassword(UUID id, String oldPass, String newPass);
    Boolean existsByEmail(String email);
    Boolean existsByUsername(String username);
    void softDelete(UUID id);
}
