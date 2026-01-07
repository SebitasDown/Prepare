package com.preparation.demo.application.service;

import com.preparation.demo.domain.model.User;
import com.preparation.demo.domain.port.in.GetAllUserUseCase;
import com.preparation.demo.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetUserService implements GetAllUserUseCase {

    private final UserRepository userRepository;

    public GetUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getUsers() {
        return userRepository.getAllUser();
    }
}
