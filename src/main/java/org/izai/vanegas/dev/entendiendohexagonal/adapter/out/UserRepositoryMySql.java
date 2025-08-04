package org.izai.vanegas.dev.entendiendohexagonal.adapter.out;

import org.izai.vanegas.dev.entendiendohexagonal.adapter.out.entity.UserEntity;
import org.izai.vanegas.dev.entendiendohexagonal.adapter.out.repository.SpringDataUserRepository;
import org.izai.vanegas.dev.entendiendohexagonal.domain.User;
import org.izai.vanegas.dev.entendiendohexagonal.dto.mapper.impl.UserEntityServiceMapper;

import org.springframework.stereotype.Repository;
import org.izai.vanegas.dev.entendiendohexagonal.port.out.UserRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class UserRepositoryMySql implements UserRepository {

    private final SpringDataUserRepository springDataUserRepository;

    private final UserEntityServiceMapper userEntityServiceMapper;



    public UserRepositoryMySql(SpringDataUserRepository springDataUserRepository,  UserEntityServiceMapper userEntityServiceMapper) {
        this.springDataUserRepository = springDataUserRepository;

        this.userEntityServiceMapper = userEntityServiceMapper;
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(user.getName());
        userEntity.setEmail(user.getEmail());
        UserEntity entity =  this.springDataUserRepository.save(userEntity);
        return userEntityServiceMapper.getUserDomainFromUserEntity(entity);
    }


    @Override
    public User findByName(String name) {
          return null;
    }

    @Override
    public List<User> findAll() {
        return
        Optional.ofNullable(this.springDataUserRepository.findAll()).orElse(Collections.emptyList())
                .stream().map(userEntityServiceMapper::getUserDomainFromUserEntity).collect(Collectors.toList());
    }
}
