package com.auth.service_authentication.infrastructure.adapter.out.persistence.adapters;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.RolDtoOut;
import com.auth.service_authentication.application.ports.out.RolReadRepositoryOut;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;
import com.auth.service_authentication.domain.model.RolModel;
import com.auth.service_authentication.domain.ports.outbound.RolRepositoryOut;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.common.PageableBuilder;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.Rol;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.PageMapper;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.RolMapperInf;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.repository.RolRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
public class RolPersistenceAdapter implements RolReadRepositoryOut, RolRepositoryOut {

    private final RolRepositoryJpa rolRepositoryJpa;
    private final RolMapperInf mapper;
    private final PageMapper pageMapper;

    @Override
    public RolModel save(RolModel rolModel) {
        Rol rol = this.mapper.toEntity(rolModel);

        Rol rolSaved = this.rolRepositoryJpa.save(rol);

        return this.mapper.toRolModel(rolSaved);
    }

    @Transactional
    @Override
    public void update(Integer id, String name) {

        Rol rol = this.rolRepositoryJpa.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rol with ID " + id + " not found"));

        rol.setName(name);
    }

    @Override
    public Optional<RolDtoOut> findById(Integer id) {
        return this.rolRepositoryJpa.findById(id)
                .map(this.mapper::toResponse);
    }

    @Override
    public Optional<RolDtoOut> findByName(String name) {
        return this.rolRepositoryJpa.findByName(name)
                .map(this.mapper::toResponse);
    }

    @Override
    public PagedDtoOut<RolDtoOut> roles(PageDtoIn pageDtoIn) {
        Pageable pageable = PageableBuilder.from(pageDtoIn);

        Page<Rol> page = this.rolRepositoryJpa.findAll(pageable);

        return this.pageMapper.map(page,this.mapper::toResponse);
    }
}
