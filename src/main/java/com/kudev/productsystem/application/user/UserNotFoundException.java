package com.kudev.productsystem.application.user;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(UUID id) {
        super("No existe el usuario con id " + id);
    }
}