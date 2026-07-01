package com.spring_rest.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring_rest.entity.Auth_Role;

public interface AuthRoleRepository extends JpaRepository<Auth_Role, Long> {

    Optional<Auth_Role> findByName(String name);

    Boolean existsByName(String name);
}
