package com.kudev.productsystem.application.user;

import com.kudev.productsystem.domain.user.Role;

public record CreateUserCommand(String username, String password, Role role) {

    // El toString de un record imprime todos los campos: así evitamos que la contraseña termine en un log.
    @Override
    public String toString() {
        return "CreateUserCommand[username=" + username + ", role=" + role + "]";
    }
}