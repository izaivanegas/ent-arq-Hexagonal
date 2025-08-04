package org.izai.vanegas.dev.entendiendohexagonal.dto.mapper;

import org.izai.vanegas.dev.entendiendohexagonal.adapter.out.entity.UserEntity;
import org.izai.vanegas.dev.entendiendohexagonal.domain.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserEntityMapper {


    UserEntityMapper INSTANCE = Mappers.getMapper(UserEntityMapper.class);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    UserEntity userDomainToEntity(User user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    User entityToUserDomain(UserEntity userEntity);
}
