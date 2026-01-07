package com.preparation.demo.domain.port.in;

import com.preparation.demo.domain.model.User;

import java.util.List;

public interface GetAllUserUseCase {
    List<User> getUsers();
}
