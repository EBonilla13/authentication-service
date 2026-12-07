package com.auth.service_authentication.infrastructure.adapter.in.rest.controller.contract;

import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.*;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangeEmailRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangePasswordRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangeUsernameRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.CreateUserRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.BaseResponse;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.PageResponse;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.UUID;


@RequestMapping("api/v1/user")
@Validated
public interface IUserContract extends IBaseContract{

    @PostMapping
    ResponseEntity<BaseResponse<UserResponse>> create(@Valid @RequestBody CreateUserRequest request);

    @PutMapping("/id/{id}/email")
    ResponseEntity<Void> changeEmail(
            @PathVariable UUID id,
            @Valid @RequestBody ChangeEmailRequest request
    );

    @PutMapping("/id/{id}/username")
    ResponseEntity<Void> changeUsername(
            @PathVariable UUID id,
            @Valid @RequestBody ChangeUsernameRequest request
    );

    @PutMapping("/id/{id}/password")
    ResponseEntity<Void> changePassword(
            @PathVariable UUID id,
            @Valid @RequestBody ChangePasswordRequest request
    );

    @GetMapping("/id/{id}")
    ResponseEntity<BaseResponse<UserResponse>> getById(@PathVariable UUID id);

    @GetMapping("/users")
    ResponseEntity<BaseResponse<PageResponse<UserResponse>>> getUsers(
           @Valid @ModelAttribute PageableRequestRest pageableRequestRest);
}
