package com.kudev.productsystem.application.user;

import com.kudev.productsystem.domain.DomainException;
import com.kudev.productsystem.domain.user.Role;
import com.kudev.productsystem.domain.user.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SetUserEnabledUseCase {

    private final UserRepository users;

    public SetUserEnabledUseCase(UserRepository users) {
        this.users = users;
    }

    @Transactional
    public UserResult execute(SetUserEnabledCommand command) {
        User user = users.findById(command.id())
                .orElseThrow(() -> new UserNotFoundException(command.id()));

        if (command.enabled()) {
            user.enable();
        } else {
            boolean isLastAdmin = user.getRole() == Role.ADMIN
                    && user.isEnabled()
                    && users.countEnabledAdmins() <= 1;
            if (isLastAdmin) {
                throw new DomainException("No puedes deshabilitar al último administrador.");
            }
            user.disable();
        }
        return UserResult.from(users.save(user));
    }
}