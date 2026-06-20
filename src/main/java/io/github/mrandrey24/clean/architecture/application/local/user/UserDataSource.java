package io.github.mrandrey24.clean.architecture.application.local.user;

import io.github.mrandrey24.clean.architecture.domain.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserDataSource {

    private final IUserDataSource repository;

    public UserDataSource(IUserDataSource repository) {
        this.repository = repository;
    }

    public Long createUser(User user) {
        repository.save(user);
        return user.getId();
    }

    public List<User> findAllUser() {
        return repository.findAll();
    }

    public User findUserByName(String name) {
        Optional<User> user = repository.findByName(name);
        return user.orElse(null);
    }

    public User findUserByEmail(String email) {
        Optional<User> user = repository.findByEmail(email);
        return user.orElse(null);
    }

    public User findUserById(Long id) {
        Optional<User> user = repository.findById(id);
        return user.orElse(null);
    }

    public void updateUser(User user) {
        repository.save(user);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
