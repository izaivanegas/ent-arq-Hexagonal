package org.izai.vanegas.dev.entendiendohexagonal.dto.mapper.impl;

import org.izai.vanegas.dev.entendiendohexagonal.domain.User;
import org.izai.vanegas.dev.entendiendohexagonal.dto.UserDTO;
import org.izai.vanegas.dev.entendiendohexagonal.dto.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserServiceMapper {

    public UserDTO getUserDTOFromUserDomain(User user) {
        return UserMapper.INSTANCE.userDomainToDTO(user);
    }

    public User getUserDomainFromUserDTO(UserDTO userDTO) {
        return UserMapper.INSTANCE.dtoToUserDomain(userDTO);
    }


}
