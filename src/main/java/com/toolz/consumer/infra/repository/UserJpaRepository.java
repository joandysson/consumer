package com.toolz.consumer.infra.repository;

import com.toolz.consumer.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(String email);
}
