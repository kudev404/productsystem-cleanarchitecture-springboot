package com.kudev.productsystem.domain.user;

import com.kudev.productsystem.domain.DomainException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserTest {

    @Test
    void usernameIsTrimmedAndLowercased() {
        User user = User.create("  Maria.Lopez ", "hash", Role.USER);

        assertThat(user.getUsername()).isEqualTo("maria.lopez");
    }

    @Test
    void usernameWithSpacesIsRejected() {
        assertThatThrownBy(() -> User.create("maria lopez", "hash", Role.USER))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void userNeedsAPasswordHashAndARole() {
        assertThatThrownBy(() -> User.create("maria", " ", Role.USER))
                .isInstanceOf(DomainException.class);
        assertThatThrownBy(() -> User.create("maria", "hash", null))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void shortPasswordIsRejected() {
        assertThatThrownBy(() -> PasswordPolicy.validate("corta"))
                .isInstanceOf(DomainException.class)
                .hasMessageContaining("al menos");
    }

    @Test
    void passwordOfEightCharactersIsAccepted() {
        PasswordPolicy.validate("12345678");
    }
}