package com.preparation.demo.infrastructure.in.web.controller;

import com.preparation.demo.domain.model.User;
import com.preparation.demo.domain.port.in.CreateUserUseCase;
import com.preparation.demo.domain.port.in.GetAllUserUseCase;
import com.preparation.demo.infrastructure.in.web.dto.request.UserRequestDto;
import com.preparation.demo.infrastructure.in.web.dto.response.UserResponseDto;
import com.preparation.demo.infrastructure.in.web.mapper.UserDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final CreateUserUseCase createUserUseCase;
    private final GetAllUserUseCase getAllUserUseCase;
    private final UserDtoMapper userDtoMapper;


    @GetMapping()
    public List<UserResponseDto> getAllUsers (){
        List<User> usuario = getAllUserUseCase.getUsers();
        return userDtoMapper.toDtoList(usuario) ;
    }

    @PostMapping()
    public UserResponseDto postUser (@RequestBody UserRequestDto userRequestDto){
        User usuario = userDtoMapper.toDomain(userRequestDto);
        return userDtoMapper.toDto (createUserUseCase.createUser(usuario.getUsername(), usuario.getPassword()));

    }

}
