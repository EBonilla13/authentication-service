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
public final class ChangePasswordRequest {

    @NotBlank(message = "Old password is required")
    private final String oldPassword;

    @NotBlank(message = "New password is required")
    private final String newPassword;
}
