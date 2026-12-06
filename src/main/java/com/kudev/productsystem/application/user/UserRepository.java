package com.kudev.productsystem.application.user;

import com.kudev.productsystem.domain.user.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(UUID id);
    boolean existsByUsername(String username);
    List<User> findAll();
    long countEnabledAdmins();
    Optional<User> findByUsername(String username);
}