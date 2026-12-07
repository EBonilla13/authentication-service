package com.auth.service_authentication.domain.ports.outbound;

import com.auth.service_authentication.domain.model.UserDetailsModel;

import java.util.Optional;
import java.util.UUID;

public interface UserDetailsRepositoryOut {

    UserDetailsModel save(UserDetailsModel userDetailsModel);
    void changeNames(UUID id, String name, String lastName);
    void changeAge(UUID id, Short age);

}
