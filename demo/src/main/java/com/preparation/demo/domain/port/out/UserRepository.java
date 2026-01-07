package com.preparation.demo.domain.port.out;

import com.preparation.demo.domain.model.User;

import java.util.List;

public interface UserRepository {
    List<User> getAllUser();
    User createUser (String username, String password);
    boolean existUsername (String username);
}
