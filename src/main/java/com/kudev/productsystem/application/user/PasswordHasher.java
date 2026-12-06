package com.kudev.productsystem.application.user;

public interface PasswordHasher {
    String hash(String rawPassword);
}