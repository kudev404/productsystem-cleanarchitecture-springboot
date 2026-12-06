package com.kudev.productsystem.application.user;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String username) {
        super("Ya existe un usuario llamado '" + username + "'.");
    }
}