package com.spring_rest.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring_rest.entity.Auth_User;

public interface AuthUserRepository extends JpaRepository<Auth_User, Long> {

    Optional<Auth_User> findByUsername(String userName);

    Boolean existsByUsername(String userName);
}
