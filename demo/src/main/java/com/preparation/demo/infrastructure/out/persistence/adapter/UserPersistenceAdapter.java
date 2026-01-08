package com.preparation.demo.infrastructure.out.persistence.adapter;

import com.preparation.demo.domain.model.User;
import com.preparation.demo.domain.port.out.UserRepository;
import com.preparation.demo.infrastructure.out.persistence.entity.UserEntity;
import com.preparation.demo.infrastructure.out.persistence.jpa.UserJpaRepository;
import com.preparation.demo.infrastructure.out.persistence.mapper.UserMapperEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserPersistenceAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserMapperEntity mapper;

    public UserPersistenceAdapter(UserJpaRepository userJpaRepository, UserMapperEntity mapper) {
        this.userJpaRepository = userJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<User> getAllUser() {
        List<UserEntity> entitie = userJpaRepository.findAll();
        return entitie.stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public User createUser(String username, String password) {
        UserEntity user = new UserEntity(
                username,
                password
        );
        UserEntity saved = userJpaRepository.save(user);

        return mapper.toDomain(saved);
    }

    @Override
    public boolean existUsername(String username) {
        return userJpaRepository.existsByUsername(username);
    }
}
