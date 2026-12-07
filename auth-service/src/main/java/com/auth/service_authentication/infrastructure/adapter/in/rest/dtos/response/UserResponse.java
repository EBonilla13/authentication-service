package com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@RequiredArgsConstructor
@Getter
@Setter
@ToString
public final class UserResponse {

    private final UUID id;
    private final String username;
    private final String email;
    private final Boolean isActive;
    private final Instant createdAt;
    private final Instant updatedAt;

}
