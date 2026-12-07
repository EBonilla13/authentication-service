package com.auth.service_authentication.infrastructure.adapter.out.persistence.repository;

import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepositoryJpa extends JpaRepository<User, UUID> {

    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
    Page<User> findByActive(Boolean isActive, Pageable pageable);

}
