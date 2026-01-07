package com.preparation.demo.application.service;

import com.preparation.demo.application.exception.AlreadyExist;
import com.preparation.demo.domain.model.User;
import com.preparation.demo.domain.port.in.CreateUserUseCase;
import com.preparation.demo.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateUserService implements CreateUserUseCase {

    private final UserRepository userRepository;

    public CreateUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(String username, String password) {
        if (userRepository.existUsername(username)){
            throw new AlreadyExist("El nomre de usuario ya existe" + username);
        }
        return userRepository.createUser(
                username,
                password
        );
    }
}
