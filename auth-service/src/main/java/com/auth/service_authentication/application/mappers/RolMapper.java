package com.auth.service_authentication.application.mappers;

import com.auth.service_authentication.application.dtos.in.rol.CommandRolDtoIn;
import com.auth.service_authentication.application.dtos.out.RolDtoOut;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.RolModel;

public class RolMapper {

    public static RolModel toRolModel(CommandRolDtoIn dtoIn, Notification notification){
        return RolModel.validate(
                null,
                dtoIn.getName(),
                notification
        );
    }

    public static RolModel toRolModel(Integer id, String name, Notification notification){
        return RolModel.validate(
                id,
                name,
                notification
        );
    }

    public static RolDtoOut toRolDtoOut(RolModel rolModel){
        return new RolDtoOut(
                rolModel.getId(),
                rolModel.getName()
        );
    }
}
