package com.yostin.SpringLogin.repository;

import com.yostin.SpringLogin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    // buscar usuario por nombre
    Optional<User> findByUsername(String username);

    // saber si el usuario existe
     boolean existsByUsername(String username);
}
