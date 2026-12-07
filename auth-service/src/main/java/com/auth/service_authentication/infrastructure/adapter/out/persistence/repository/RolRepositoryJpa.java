package com.auth.service_authentication.infrastructure.adapter.out.persistence.repository;

import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepositoryJpa extends JpaRepository<Rol, Integer> {
    Optional<Rol> findByName(String name);
}
