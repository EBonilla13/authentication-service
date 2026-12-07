package com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@RequiredArgsConstructor
@Getter
@ToString
@EqualsAndHashCode
public final class ChangeUsernameRequest {

    @NotBlank(message = "Username is required")
    private final String username;

}
