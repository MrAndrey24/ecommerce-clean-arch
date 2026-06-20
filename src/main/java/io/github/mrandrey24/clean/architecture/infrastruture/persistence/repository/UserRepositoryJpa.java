package io.github.mrandrey24.clean.architecture.infrastruture.persistence.repository;

import io.github.mrandrey24.clean.architecture.infrastruture.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepositoryJpa extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByName(String name);
    Optional<UserEntity> findByEmail(String email);
}
