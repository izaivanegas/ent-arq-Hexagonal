package org.izai.vanegas.dev.entendiendohexagonal.dto.mapper.impl;

import org.izai.vanegas.dev.entendiendohexagonal.adapter.out.entity.UserEntity;
import org.izai.vanegas.dev.entendiendohexagonal.domain.User;
import org.izai.vanegas.dev.entendiendohexagonal.dto.mapper.UserEntityMapper;
import org.springframework.stereotype.Service;

@Service
public class UserEntityServiceMapper {

    public UserEntity getuserEntityFromUserDomain(User user){
        return UserEntityMapper.INSTANCE.userDomainToEntity(user);
    }

    public User getUserDomainFromUserEntity(UserEntity userEntity){
        return UserEntityMapper.INSTANCE.entityToUserDomain(userEntity);
    }

}
