package io.github.mrandrey24.clean.architecture.application.repository.user;

import io.github.mrandrey24.clean.architecture.application.local.user.UserDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserRepository implements IUserRepository{

    private final UserDataSource dataSource;
    private final PasswordEncoder passwordEncoder;

    public UserRepository(UserDataSource dataSource, PasswordEncoder passwordEncoder) {
        this.dataSource = dataSource;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Long save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        dataSource.createUser(user);

        return user.getId();
    }

    @Override
    public List<User> findAll() {
        return dataSource.findAllUser();
    }

    @Override
    public Optional<User> findByName(String name) {
        return Optional.ofNullable(dataSource.findUserByName(name));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(dataSource.findUserByEmail(email));
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(dataSource.findUserById(id));
    }

    @Override
    public void updateUser(User user) {
        dataSource.updateUser(user);
    }

    @Override
    public void deleteById(Long id) {
        dataSource.deleteById(id);
    }
}
