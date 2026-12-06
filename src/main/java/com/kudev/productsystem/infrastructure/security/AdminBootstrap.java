package com.kudev.productsystem.infrastructure.security;

import com.kudev.productsystem.application.user.CreateUserCommand;
import com.kudev.productsystem.application.user.CreateUserUseCase;
import com.kudev.productsystem.application.user.UserRepository;
import com.kudev.productsystem.application.user.UsernameAlreadyExistsException;
import com.kudev.productsystem.domain.user.Role;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
class AdminBootstrap implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminBootstrap.class);

    private final UserRepository users;
    private final CreateUserUseCase createUser;
    private final String username;
    private final String password;

    AdminBootstrap(UserRepository users,
                   CreateUserUseCase createUser,
                   @Value("${app.bootstrap-admin.username:}") String username,
                   @Value("${app.bootstrap-admin.password:}") String password) {
        this.users = users;
        this.createUser = createUser;
        this.username = username;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (users.countEnabledAdmins() > 0) {
            return;
        }
        if (username.isBlank() || password.isBlank()) {
            log.warn("No hay administradores y no se configuró ADMIN_USERNAME / ADMIN_PASSWORD.");
            return;
        }
        try {
            createUser.execute(new CreateUserCommand(username, password, Role.ADMIN));
            log.info("Administrador inicial '{}' creado.", username);
        } catch (UsernameAlreadyExistsException e) {
            log.warn("El usuario '{}' ya existe pero no es un administrador activo.", username);
        }
    }
}