package com.kudev.productsystem.application.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListUsersUseCase {

    private final UserRepository users;

    public ListUsersUseCase(UserRepository users) {
        this.users = users;
    }

    @Transactional(readOnly = true)
    public List<UserResult> execute() {
        return users.findAll().stream().map(UserResult::from).toList();
    }
}