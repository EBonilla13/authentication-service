package com.auth.service_authentication.application.ports.in.userdetails;

import java.util.UUID;

public interface IChangeAgeUseCase {
    void execute(UUID id, Short age);
}
