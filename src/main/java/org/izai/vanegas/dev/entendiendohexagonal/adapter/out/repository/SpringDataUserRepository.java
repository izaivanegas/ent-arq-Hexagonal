package org.izai.vanegas.dev.entendiendohexagonal.adapter.out.repository;

import org.izai.vanegas.dev.entendiendohexagonal.adapter.out.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {


    List<UserEntity> findByName(String name);
}
