package com.auth.service_authentication.infrastructure.adapter.in.rest.controller;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.in.user.ChangeEmailDtoIn;
import com.auth.service_authentication.application.dtos.in.user.ChangePasswordDtoIn;
import com.auth.service_authentication.application.dtos.in.user.ChangeUsernameDtoIn;
import com.auth.service_authentication.application.dtos.in.user.CreateUserDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.application.ports.in.user.*;
import com.auth.service_authentication.infrastructure.adapter.in.rest.controller.contract.IUserContract;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.*;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangeEmailRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangePasswordRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.ChangeUsernameRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.user.CreateUserRequest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.BaseResponse;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.PageResponse;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.UserResponse;
import com.auth.service_authentication.infrastructure.adapter.in.rest.mappers.PageMapperRest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.mappers.UserMapperRest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

@RequiredArgsConstructor
public class UserControllerRest implements IUserContract {

    private final UserMapperRest userMapperRest;
    private final PageMapperRest pageMapperRest;
    private final ICreateUserUseCase iCreateUserUseCase;
    private final IChangeEmailUseCase iChangeEmailUseCase;
    private final IChangeUsernameUseCase iChangeUsernameUseCase;
    private final IChangePasswordUseCase iChangePasswordUseCase;
    private final IFindByIdUseCase iFindByIdUseCase;
    private final IGetUsersUseCase iGetUsersUseCase;

    @Override
    public ResponseEntity<BaseResponse<UserResponse>> create(CreateUserRequest request) {

        // Map to Application input DTO
        CreateUserDtoIn dtoIn = userMapperRest.createUserDtoIn(request);

        // Call the create use case
        UserDtoOut dtoOut = iCreateUserUseCase.execute(dtoIn);

        // Map to Rest output DTO
        UserResponse response = userMapperRest.toUserResponse(dtoOut);

        return ResponseEntity.ok(BaseResponse.success(response));
    }

    @Override
    public ResponseEntity<Void> changeEmail(UUID id, ChangeEmailRequest request) {

        // Map to Application input DTO
        ChangeEmailDtoIn dtoIn = userMapperRest.changeEmailDtoIn(request);

        // Call the change email use case (void)
        iChangeEmailUseCase.execute(id, dtoIn);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @Override
    public ResponseEntity<Void> changeUsername(UUID id, ChangeUsernameRequest request) {

        // Map to application input DTO
        ChangeUsernameDtoIn dtoIn = userMapperRest.changeUsernameDtoIn(request);

        // Call the change username use case (void)
        iChangeUsernameUseCase.execute(id, dtoIn);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @Override
    public ResponseEntity<Void> changePassword(UUID id, ChangePasswordRequest request) {

        // Map to application input DTO
        ChangePasswordDtoIn changePasswordDtoIn = userMapperRest.changePasswordDtoIn(request);

        // Call the change password use case (void)
        iChangePasswordUseCase.execute(id, changePasswordDtoIn);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @Override
    public ResponseEntity<BaseResponse<UserResponse>> getById(UUID id) {

        // Call to use case
        UserDtoOut userDtoOut = iFindByIdUseCase.execute(id);

        // Map to rest output DTO
        UserResponse userResponse = userMapperRest.toUserResponse(userDtoOut);

        return ResponseEntity.ok(BaseResponse.success(userResponse));
    }

    @Override
    public ResponseEntity<BaseResponse<PageResponse<UserResponse>>> getUsers(
            PageableRequestRest pageableRequestRest) {

        PageDtoIn pageDtoIn = pageMapperRest.pageDtoIn(pageableRequestRest);

        PagedDtoOut<UserDtoOut> pagedDtoOut = iGetUsersUseCase.getUsers(pageDtoIn);

        PageResponse<UserResponse> pageResponse = pageMapperRest.map(
                pagedDtoOut,
                userMapperRest::toUserResponse);

        return ResponseEntity.ok(
                BaseResponse.success(
                        pageResponse
                ));
    }

}
