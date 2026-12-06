package com.kudev.productsystem.application.user;

import com.kudev.productsystem.domain.user.PasswordPolicy;
import com.kudev.productsystem.domain.user.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateUserUseCase {

    private final UserRepository users;
    private final PasswordHasher hasher;

    public CreateUserUseCase(UserRepository users, PasswordHasher hasher) {
        this.users = users;
        this.hasher = hasher;
    }

    @Transactional
    public UserResult execute(CreateUserCommand command) {
        PasswordPolicy.validate(command.password());

        User user = User.create(command.username(), hasher.hash(command.password()), command.role());

        if (users.existsByUsername(user.getUsername())) {
            throw new UsernameAlreadyExistsException(user.getUsername());
        }
        return UserResult.from(users.save(user));
    }
}