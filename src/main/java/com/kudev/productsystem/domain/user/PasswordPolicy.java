package com.kudev.productsystem.domain.user;

import com.kudev.productsystem.domain.DomainException;

import java.nio.charset.StandardCharsets;

public final class PasswordPolicy {

    public static final int MIN_LENGTH = 6;
    public static final int MAX_BYTES = 72; // BCrypt ignora lo que pase de 72 bytes

    private PasswordPolicy() {}

    public static void validate(String rawPassword) {
        if (rawPassword == null || rawPassword.length() < MIN_LENGTH) {
            throw new DomainException(
                    "La contraseña debe tener al menos " + MIN_LENGTH + " caracteres.");
        }
        if (rawPassword.getBytes(StandardCharsets.UTF_8).length > MAX_BYTES) {
            throw new DomainException("La contraseña es demasiado larga.");
        }
    }
}