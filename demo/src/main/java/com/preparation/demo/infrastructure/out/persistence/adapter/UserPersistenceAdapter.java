package com.preparation.demo.infrastructure.out.persistence.adapter;

import com.preparation.demo.domain.model.User;
import com.preparation.demo.domain.port.out.UserRepository;
import com.preparation.demo.infrastructure.out.persistence.jpa.UserJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserPersistenceAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;

    public UserPersistenceAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public List<User> getAllUser() {
        return List.of();
    }

    @Override
    public User createUser(String username, String password) {
        return null;
    }

    @Override
    public boolean existUsername(String username) {
        return false;
    }
}
