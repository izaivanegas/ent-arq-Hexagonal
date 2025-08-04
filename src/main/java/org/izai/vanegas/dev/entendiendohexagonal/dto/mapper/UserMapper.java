package org.izai.vanegas.dev.entendiendohexagonal.dto.mapper;

import org.izai.vanegas.dev.entendiendohexagonal.domain.User;
import org.izai.vanegas.dev.entendiendohexagonal.dto.UserDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(target = "id", ignore = true) // Ignora el campo "id" porque UserDTO no lo tiene
    @Mapping(target = "name", source = "name") // Mapea "name"
    @Mapping(target = "email", source = "email") // Mapea "email"
    UserDTO userDomainToDTO(User user);

    @Mapping(target = "id", ignore = true) // En ma
    User dtoToUserDomain(UserDTO userDTO);


}
