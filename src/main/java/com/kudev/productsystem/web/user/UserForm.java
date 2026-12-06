package com.kudev.productsystem.web.user;

import com.kudev.productsystem.domain.user.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserForm {

    @NotBlank(message = "El usuario es obligatorio.")
    @Size(max = 50, message = "Máximo 50 caracteres.")
    private String username;

    @NotBlank(message = "La contraseña es obligatoria.")
    private String password;

    @NotNull(message = "Selecciona un rol.")
    private Role role;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}