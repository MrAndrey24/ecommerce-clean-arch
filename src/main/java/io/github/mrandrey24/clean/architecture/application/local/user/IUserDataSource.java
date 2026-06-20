package io.github.mrandrey24.clean.architecture.application.local.user;

import io.github.mrandrey24.clean.architecture.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserDataSource extends JpaRepository<User, Long> {
    Optional<User> findByName(String name);
    Optional<User> findByEmail(String email);
}
