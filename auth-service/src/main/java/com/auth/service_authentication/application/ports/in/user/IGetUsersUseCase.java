package com.auth.service_authentication.application.ports.in.user;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;

public interface IGetUsersUseCase {
    PagedDtoOut<UserDtoOut> getUsers(PageDtoIn page);
}
