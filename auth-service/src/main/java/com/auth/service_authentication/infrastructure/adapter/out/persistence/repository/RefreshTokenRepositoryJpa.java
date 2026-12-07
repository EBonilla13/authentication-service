package com.auth.service_authentication.infrastructure.adapter.out.persistence.repository;

import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepositoryJpa extends JpaRepository<RefreshToken, UUID> {
}
