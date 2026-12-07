package com.auth.service_authentication.infrastructure.adapter.out.persistence.repository;

import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepositoryJpa extends JpaRepository<Permission, Integer> {
    Optional<Permission> findByName(String name);
}
