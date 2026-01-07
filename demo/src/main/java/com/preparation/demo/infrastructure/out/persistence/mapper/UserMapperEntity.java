package com.preparation.demo.infrastructure.out.persistence.mapper;

import com.preparation.demo.domain.model.User;
import com.preparation.demo.infrastructure.out.persistence.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapperEntity {

   UserEntity toEntity (User user);
   User toDomain (UserEntity userEntity);
}
