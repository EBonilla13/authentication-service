package com.auth.service_authentication.application.usecases.user;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.application.ports.in.user.IGetUsersUseCase;
import com.auth.service_authentication.application.ports.out.UserReadRepositoryOut;

public class GetUsersUseCase implements IGetUsersUseCase {

    private final UserReadRepositoryOut userReadRepositoryOut;

    public GetUsersUseCase(UserReadRepositoryOut userReadRepositoryOut) {
        this.userReadRepositoryOut = userReadRepositoryOut;
    }

    @Override
    public PagedDtoOut<UserDtoOut> getUsers(PageDtoIn page) {
        return userReadRepositoryOut.users(page);
    }
}
