package com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers;

import com.auth.service_authentication.application.dtos.out.RolDtoOut;
import com.auth.service_authentication.domain.model.RolModel;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.Rol;
import org.springframework.stereotype.Component;

@Component
public class RolMapperInf {

    public RolMapperInf(){}

    public Rol toEntity(RolModel rolModel){
        return new Rol(
                rolModel.getId(),
                rolModel.getName()
        );
    }

    public RolModel toRolModel(Rol rol){
        return RolModel.restore(
                rol.getId(),
                rol.getName()
        );
    }

    public RolDtoOut toResponse(Rol rol){
        return new RolDtoOut(
                rol.getId(),
                rol.getName()
        );
    }
}
