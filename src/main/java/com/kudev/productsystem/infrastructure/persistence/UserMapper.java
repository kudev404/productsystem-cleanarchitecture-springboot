package com.kudev.productsystem.infrastructure.persistence;

import com.kudev.productsystem.domain.user.User;

final class UserMapper {

    private UserMapper() {}

    static UserJpaEntity toEntity(User user) {
        return new UserJpaEntity(user.getId(), user.getUsername(), user.getPasswordHash(),
                user.getRole(), user.isEnabled());
    }

    static User toDomain(UserJpaEntity entity) {
        return User.restore(entity.getId(), entity.getUsername(), entity.getPasswordHash(),
                entity.getRole(), entity.isEnabled());
    }
}