package com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers;

import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.domain.model.UserModel;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapperInf {

    public UserMapperInf(){}

    public User toEntity(UserModel userModel){
        return new User(
                userModel.getId(),
                userModel.getUsername(),
                userModel.getEmail(),
                userModel.getPassword(),
                userModel.getActive()
        );
    }

    public UserModel toModel(User user){
        return UserModel.restore(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getIsActive()
        );
    }

    public UserDtoOut toUserResponse(User user){
        return new UserDtoOut(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getIsActive(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
