package org.example.muhan.security.repository;

import org.example.muhan.security.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

    Boolean existsByUsername(String username);

    UserEntity findByUsername(String username);

    String findPasswordByUuid(String uuid);
}
