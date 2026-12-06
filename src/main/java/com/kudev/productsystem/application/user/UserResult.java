package com.kudev.productsystem.application.user;

import com.kudev.productsystem.domain.user.Role;
import com.kudev.productsystem.domain.user.User;

import java.util.UUID;

public record UserResult(UUID id, String username, Role role, boolean enabled) {

    static UserResult from(User user) {
        return new UserResult(user.getId(), user.getUsername(), user.getRole(), user.isEnabled());
    }
}