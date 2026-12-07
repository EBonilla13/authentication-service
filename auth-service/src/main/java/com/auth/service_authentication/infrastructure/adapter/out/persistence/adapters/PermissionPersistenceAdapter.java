package com.auth.service_authentication.infrastructure.adapter.out.persistence.adapters;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.PermissionDtoOut;
import com.auth.service_authentication.application.ports.out.PermissionReadRepositoryOut;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;
import com.auth.service_authentication.domain.model.PermissionModel;
import com.auth.service_authentication.domain.ports.outbound.PermissionRepositoryOut;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.common.PageableBuilder;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.Permission;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.PageMapper;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.PermissionMapperInf;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.repository.PermissionRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
public class PermissionPersistenceAdapter implements PermissionRepositoryOut, PermissionReadRepositoryOut {

    private final PermissionRepositoryJpa permissionRepositoryJpa;
    private final PermissionMapperInf mapper;
    private final PageMapper pageMapper;

    @Override
    public PermissionModel save(PermissionModel permissionModel) {

        Permission permission = this.mapper.toEntity(permissionModel);

        Permission permissionSaved = this.permissionRepositoryJpa.save(permission);

        return this.mapper.toPermissionModel(permissionSaved);
    }

    @Transactional
    @Override
    public void update(Integer id, String name) {
        Permission permission = this.permissionRepositoryJpa.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission with ID " + id + " not found"));

        permission.setName(name);
    }

    @Override
    public Optional<PermissionDtoOut> findById(Integer id) {
        return this.permissionRepositoryJpa.findById(id)
                .map(this.mapper::toResponse);
    }

    @Override
    public Optional<PermissionDtoOut> findByName(String name) {
        return this.permissionRepositoryJpa.findByName(name)
                .map(this.mapper::toResponse);
    }

    @Override
    public PagedDtoOut<PermissionDtoOut> permissions(PageDtoIn pageDtoIn) {

        Pageable pageable = PageableBuilder.from(pageDtoIn);

        Page<Permission> page = this.permissionRepositoryJpa.findAll(pageable);

        return this.pageMapper.map(
                page,
                this.mapper::toResponse
        );
    }
}
