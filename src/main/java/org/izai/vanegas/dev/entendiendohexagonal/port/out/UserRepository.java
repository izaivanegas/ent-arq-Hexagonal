package org.izai.vanegas.dev.entendiendohexagonal.port.out;

import org.izai.vanegas.dev.entendiendohexagonal.domain.User;

import java.util.List;

public interface UserRepository {

    User save(User user);

    User findByName(String name);

    List<User> findAll();


}
