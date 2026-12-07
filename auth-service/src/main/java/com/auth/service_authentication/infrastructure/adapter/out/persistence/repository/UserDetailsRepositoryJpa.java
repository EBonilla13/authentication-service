package com.auth.service_authentication.infrastructure.adapter.out.persistence.repository;

import com.auth.service_authentication.infrastructure.adapter.out.persistence.entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserDetailsRepositoryJpa extends JpaRepository<UserDetails, UUID> {
}
