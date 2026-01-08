package com.preparation.demo.infrastructure.in.web.mapper;

import com.preparation.demo.domain.model.User;
import com.preparation.demo.infrastructure.in.web.dto.request.UserRequestDto;
import com.preparation.demo.infrastructure.in.web.dto.response.UserResponseDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDtoMapper {

    User toDomain (UserRequestDto userRequestDto);
    UserResponseDto toDto (User user);
    List<UserResponseDto> toDtoList (List<User> user);
}
