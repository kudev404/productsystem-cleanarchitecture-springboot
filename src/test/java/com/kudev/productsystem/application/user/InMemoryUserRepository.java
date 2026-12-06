package com.kudev.productsystem.application.user;

import com.kudev.productsystem.domain.user.Role;
import com.kudev.productsystem.domain.user.User;

import java.util.*;

class InMemoryUserRepository implements UserRepository {

    private final Map<UUID, User> store = new HashMap<>();

    @Override
    public User save(User user) {
        store.put(user.getId(), user);
        return user;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean existsByUsername(String username) {
        return store.values().stream().anyMatch(u -> u.getUsername().equals(username));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public long countEnabledAdmins() {
        return store.values().stream()
                .filter(u -> u.getRole() == Role.ADMIN && u.isEnabled())
                .count();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return Optional.empty();
    }
}