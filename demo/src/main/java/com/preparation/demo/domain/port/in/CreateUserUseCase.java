package com.preparation.demo.domain.port.in;

import com.preparation.demo.domain.model.User;

public interface CreateUserUseCase {
    User createUser(String username, String password);
}
