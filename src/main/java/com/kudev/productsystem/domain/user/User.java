package com.kudev.productsystem.domain.user;

import com.kudev.productsystem.domain.DomainException;

import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

public class User {

    private static final Pattern USERNAME = Pattern.compile("^[a-z0-9._-]{3,50}$");

    private final UUID id;
    private final String username;
    private String passwordHash;
    private Role role;
    private boolean enabled;

    private User(UUID id, String username, String passwordHash, Role role, boolean enabled) {
        this.id = Objects.requireNonNull(id, "id");
        this.username = normalizeUsername(username);
        this.passwordHash = requireHash(passwordHash);
        this.role = requireRole(role);
        this.enabled = enabled;
    }

    public static User create(String username, String passwordHash, Role role) {
        return new User(UUID.randomUUID(), username, passwordHash, role, true);
    }

    public static User restore(UUID id, String username, String passwordHash,
                               Role role, boolean enabled) {
        return new User(id, username, passwordHash, role, enabled);
    }

    public void changeRole(Role role) { this.role = requireRole(role); }
    public void changePasswordHash(String hash) { this.passwordHash = requireHash(hash); }
    public void enable() { enabled = true; }
    public void disable() { enabled = false; }

    public UUID getId() { return id; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public Role getRole() { return role; }
    public boolean isEnabled() { return enabled; }

    private static String normalizeUsername(String username) {
        String normalized = username == null ? "" : username.trim().toLowerCase(Locale.ROOT);
        if (!USERNAME.matcher(normalized).matches()) {
            throw new DomainException(
                    "El usuario debe tener entre 3 y 50 caracteres: letras, números, punto, guion o guion bajo.");
        }
        return normalized;
    }

    private static String requireHash(String hash) {
        if (hash == null || hash.isBlank()) {
            throw new DomainException("El usuario necesita una contraseña.");
        }
        return hash;
    }

    private static Role requireRole(Role role) {
        if (role == null) {
            throw new DomainException("El usuario necesita un rol.");
        }
        return role;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof User other && id.equals(other.id));
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}