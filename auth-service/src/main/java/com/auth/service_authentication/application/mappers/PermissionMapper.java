package com.auth.service_authentication.application.mappers;

import com.auth.service_authentication.application.dtos.in.permission.CommandPermissionDtoIn;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.PermissionModel;

public class PermissionMapper {

    public static PermissionModel toPermissionModel(
            CommandPermissionDtoIn dtoIn, Notification notification){
        return PermissionModel.validate(
                null,
                dtoIn.getName(),
                notification
        );
    }

    public static PermissionModel toPermissionModel(
            Integer id, CommandPermissionDtoIn dtoIn, Notification notification){
        return PermissionModel.validate(
                id,
                dtoIn.getName(),
                notification
        );
    }

    public static PermissionDtoOut toPermissionDtoOut(PermissionModel permissionModel){
        return new PermissionDtoOut(
                permissionModel.getId(),
                permissionModel.getName()
        );
    }
}
