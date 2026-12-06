package com.kudev.productsystem.infrastructure.persistence;

import com.kudev.productsystem.domain.user.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

interface SpringDataUserRepository extends JpaRepository<UserJpaEntity, UUID> {

    Optional<UserJpaEntity> findByUsername(String username);

    boolean existsByUsername(String username);

    long countByRoleAndEnabled(Role role, boolean enabled);
}