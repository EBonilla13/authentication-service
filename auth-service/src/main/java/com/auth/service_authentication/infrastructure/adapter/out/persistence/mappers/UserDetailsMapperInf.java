package com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers;

import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;
import com.auth.service_authentication.domain.model.UserDetailsModel;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class UserDetailsMapperInf {

    public UserDetailsMapperInf(){}

    public UserDetails toEntity(UserDetailsModel model){
        return new UserDetails(
                model.getUserId(),
                model.getUserName(),
                model.getLastName(),
                model.getAge(),
                model.getActive(),
                null
        );
    }

    public UserDetailsModel toModel(UserDetails userDetails){
        return UserDetailsModel.restore(
                userDetails.getUserId(),
                userDetails.getName(),
                userDetails.getLastName(),
                userDetails.getAge(),
                userDetails.getIsActive()
        );
    }

    public UserDetailsDtoOut toResponse(UserDetails userDetails){
        return new UserDetailsDtoOut(
                userDetails.getUserId(),
                userDetails.getName(),
                userDetails.getLastName(),
                userDetails.getAge(),
                userDetails.getIsActive(),
                userDetails.getCreatedAt(),
                userDetails.getUpdatedAt()
        );
    }
}
