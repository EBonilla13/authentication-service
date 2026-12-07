package com.auth.service_authentication.infrastructure.adapter.out.persistence.adapters;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.application.dtos.out.UserDtoOut;
import com.auth.service_authentication.application.ports.out.UserReadRepositoryOut;
import com.auth.service_authentication.domain.exceptions.DifferentPasswordsException;
import com.auth.service_authentication.domain.exceptions.ResourceNotFoundException;
import com.auth.service_authentication.domain.model.UserModel;
import com.auth.service_authentication.domain.ports.outbound.UserRepositoryOut;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.common.PageableBuilder;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.User;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.PageMapper;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.mappers.UserMapperInf;
import com.auth.service_authentication.infrastructure.adapter.out.persistence.repository.UserRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepositoryOut, UserReadRepositoryOut {

    private final UserRepositoryJpa userRepositoryJpa;
    private final UserMapperInf userMapperInf;
    private final PasswordEncoder passwordEncoder;
    private final PageMapper pageMapper;

    @Override
    public UserModel save(UserModel userModel) {
        User user = userMapperInf.toEntity(userModel);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User userSaved = userRepositoryJpa.save(user);

        return userMapperInf.toModel(userSaved);
    }

    @Override
    @Transactional
    public void changeUsername(UUID id, String username) {
        // Para este metodo que plantea la actualizacion de solo un dato de la entidad guardada en BD se contempla el uso de Dirty checking
        // Dentro del metodo con la anotacion @Transactional, al buscar el objeto en la base de datos Hibernate lo almacena en memoria como
        // como un objeto cargado, al cambiar un dato del objeto gestionado por hibernate pasa a modo "Dirty" asi mismo al salir del metodo
        // transaccional Hibernate aplica la sincronizacion (FLUSH) y genera UPDATE con los datos modificados evitando usar el metod save().

        User userStored = validateById(id);

        userStored.setUsername(username);
    }

    @Override
    @Transactional
    public void changeEmail(UUID id, String email){
        User userStored = validateById(id);

        userStored.setEmail(email);
    }

    @Override
    @Transactional
    public void changePassword(UUID id, String oldPass, String newPass) {
        User userStored = validateById(id);

        if (passwordEncoder.matches(oldPass, userStored.getPassword()))
            throw new DifferentPasswordsException("Your password does not match");

        userStored.setPassword(newPass);
    }

    @Override
    public Boolean existsByEmail(String email) {
        return userRepositoryJpa.existsByEmail(email);
    }

    @Override
    public Boolean existsByUsername(String username) {
        return userRepositoryJpa.existsByUsername(username);
    }

    @Override
    public void softDelete(UUID id) {
        if (userRepositoryJpa.existsById(id))
            throw new ResourceNotFoundException("User not found");

        userRepositoryJpa.deleteById(id);

    }

    @Override
    public Optional<UserDtoOut> findById(UUID id) {
        return userRepositoryJpa.findById(id)
                .map(userMapperInf::toUserResponse);
    }

    @Override
    public PagedDtoOut<UserDtoOut> users(PageDtoIn pageDtoIn) {

        Pageable pageable = PageableBuilder.from(pageDtoIn);

        Page<User> page = userRepositoryJpa.findAll(pageable);

        return pageMapper.map(
                page,
                userMapperInf::toUserResponse
        );
    }

    @Override
    public PagedDtoOut<UserDtoOut> usersByActive(Boolean active, PageDtoIn pageDtoIn) {

        Pageable pageable = PageableBuilder.from(pageDtoIn);

        Page<User> page = userRepositoryJpa.findByActive(active, pageable);

        return pageMapper.map(
                page,
                userMapperInf::toUserResponse
        );
    }

    private User validateById(UUID id){
        return userRepositoryJpa.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + id + " not found."));
    }
}
