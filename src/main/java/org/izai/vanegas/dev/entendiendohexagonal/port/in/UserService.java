package org.izai.vanegas.dev.entendiendohexagonal.port.in;

import org.izai.vanegas.dev.entendiendohexagonal.domain.User;
import org.izai.vanegas.dev.entendiendohexagonal.dto.UserDTO;

import java.util.List;

public interface UserService {

    User registerUser(UserDTO userDTO);

    List<UserDTO> findAll();

}


