package com.kudev.productsystem.application.user;

import com.kudev.productsystem.domain.DomainException;
import com.kudev.productsystem.domain.user.Role;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserUseCasesTest {

    private final InMemoryUserRepository repository = new InMemoryUserRepository();
    private final PasswordHasher fakeHasher = raw -> "hashed:" + raw;
    private final CreateUserUseCase createUser = new CreateUserUseCase(repository, fakeHasher);
    private final SetUserEnabledUseCase setEnabled = new SetUserEnabledUseCase(repository);

    @Test
    void storesTheHashNeverThePlainPassword() {
        createUser.execute(new CreateUserCommand("maria", "secreto123", Role.USER));

        String stored = repository.findAll().getFirst().getPasswordHash();

        assertThat(stored).isEqualTo("hashed:secreto123");
    }

    @Test
    void rejectsDuplicatedUsername() {
        createUser.execute(new CreateUserCommand("maria", "secreto123", Role.USER));

        assertThatThrownBy(() -> createUser.execute(new CreateUserCommand("MARIA", "otraclave1", Role.USER)))
                .isInstanceOf(UsernameAlreadyExistsException.class);
    }

    @Test
    void rejectsShortPassword() {
        assertThatThrownBy(() -> createUser.execute(new CreateUserCommand("maria", "corta", Role.USER)))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void lastAdminCannotBeDisabled() {
        UserResult admin = createUser.execute(new CreateUserCommand("admin", "secreto123", Role.ADMIN));

        assertThatThrownBy(() -> setEnabled.execute(new SetUserEnabledCommand(admin.id(), false)))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("último administrador");
    }

    @Test
    void anAdminCanBeDisabledWhenAnotherOneRemains() {
        UserResult first = createUser.execute(new CreateUserCommand("admin", "secreto123", Role.ADMIN));
        createUser.execute(new CreateUserCommand("admin2", "secreto123", Role.ADMIN));

        UserResult disabled = setEnabled.execute(new SetUserEnabledCommand(first.id(), false));

        assertThat(disabled.enabled()).isFalse();
    }
}