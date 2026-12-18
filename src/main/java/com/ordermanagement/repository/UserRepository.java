package com.ordermanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ordermanagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}


//What these methods do:
//- findByEmail() – Finds a user using their email during login.
//- existsByEmail() – Checks whether an email is already registered.
//- JpaRepository<User, Long> – Provides built-in database operations.