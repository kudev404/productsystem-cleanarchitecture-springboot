package com.kudev.productsystem.infrastructure.persistence;

import com.kudev.productsystem.application.user.UserRepository;
import com.kudev.productsystem.domain.user.Role;
import com.kudev.productsystem.domain.user.User;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
class JpaUserRepository implements UserRepository {

    private final SpringDataUserRepository jpa;

    JpaUserRepository(SpringDataUserRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public User save(User user) {
        return UserMapper.toDomain(jpa.save(UserMapper.toEntity(user)));
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jpa.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpa.findByUsername(username).map(UserMapper::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpa.existsByUsername(username);
    }

    @Override
    public List<User> findAll() {
        return jpa.findAll(Sort.by("username")).stream().map(UserMapper::toDomain).toList();
    }

    @Override
    public long countEnabledAdmins() {
        return jpa.countByRoleAndEnabled(Role.ADMIN, true);
    }
}