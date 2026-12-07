package com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers;

import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.domain.model.PermissionModel;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.Permission;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapperInf {

    public PermissionMapperInf(){}

    public Permission toEntity(PermissionModel permissionModel){
        return new Permission(
                permissionModel.getId(),
                permissionModel.getName()
        );
    }

    public PermissionModel toPermissionModel(Permission permission){
        return PermissionModel.restore(permission.getId(), permission.getName());
    }

    public PermissionDtoOut toResponse(Permission permission){
        return new PermissionDtoOut(permission.getId(), permission.getName());
    }
}
