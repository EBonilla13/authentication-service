package com.auth.service_authentication.infrastructure.adapter.out.persistence.adapters;

import com.auth.service_authentication.application.dtos.out.UserDetailsDtoOut;
import com.auth.service_authentication.application.ports.out.UserDetailsReadRepositoryOut;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;
import com.auth.service_authentication.domain.model.UserDetailsModel;
import com.auth.service_authentication.domain.ports.outbound.UserDetailsRepositoryOut;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.UserDetails;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.PageMapper;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.UserDetailsMapperInf;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.repository.UserDetailsRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
public class UserDetailsPersistenceAdapter implements UserDetailsReadRepositoryOut, UserDetailsRepositoryOut {

    private final UserDetailsRepositoryJpa userDetailsRepositoryJpa;
    private final UserDetailsMapperInf userDetailsMapperInf;
    private final PageMapper pageMapper;

    @Override
    public UserDetailsModel save(UserDetailsModel userDetailsModel) {

        UserDetails userDetails = this.userDetailsMapperInf.toEntity(userDetailsModel);

        UserDetails userDetailSaved = this.userDetailsRepositoryJpa.save(userDetails);

        return this.userDetailsMapperInf.toModel(userDetailSaved);
    }

    @Transactional
    @Override
    public void changeNames(UUID id, String name, String lastName) {
        UserDetails userDetails = searchById(id);

        userDetails.setName(name);
        userDetails.setLastName(lastName);
    }

    @Transactional
    @Override
    public void changeAge(UUID id, Short age) {

        UserDetails userDetails = searchById(id);

        userDetails.setAge(age);
    }

    @Override
    public UserDetailsDtoOut findByUUID(UUID id) {
        return this.userDetailsRepositoryJpa.findById(id)
                .map(this.userDetailsMapperInf::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User details not found"));
    }

    private UserDetails searchById(UUID id){
        return this.userDetailsRepositoryJpa.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User details with ID " + id + " not found"));
    }
}
