package io.github.mrandrey24.clean.architecture.application.repository.user;

import io.github.mrandrey24.clean.architecture.domain.entities.User;

import java.util.List;
import java.util.Optional;

public interface IUserRepository {
    Long save(User user);
    List<User> findAll();
    Optional<User> findByName(String name);
    Optional<User> findByEmail(String email);
    Optional<User> findById(Long id);
    void updateUser(User user);
    void deleteById(Long id);
}
