package org.izai.vanegas.dev.entendiendohexagonal.port.in.impl;

import org.izai.vanegas.dev.entendiendohexagonal.domain.User;
import org.izai.vanegas.dev.entendiendohexagonal.dto.UserDTO;
import org.izai.vanegas.dev.entendiendohexagonal.dto.mapper.UserMapper;
import org.izai.vanegas.dev.entendiendohexagonal.port.in.UserService;
import org.izai.vanegas.dev.entendiendohexagonal.port.out.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerUser(UserDTO userDTO) {
        User user = UserMapper.INSTANCE.dtoToUserDomain(userDTO);
        return this.userRepository.save(user);
    }

    @Override
    public List<UserDTO> findAll() {
        return this.userRepository.findAll().stream().map(UserMapper.INSTANCE::userDomainToDTO).toList();
    }
}
