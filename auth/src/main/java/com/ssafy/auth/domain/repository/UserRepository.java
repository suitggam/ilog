package com.ssafy.auth.domain.repository;

import java.util.Optional;

import com.ssafy.auth.domain.model.aggregate.User;

public interface UserRepository {
    User save(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findById(long id);
}