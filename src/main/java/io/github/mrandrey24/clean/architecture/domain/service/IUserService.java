package io.github.mrandrey24.clean.architecture.domain.service;

import io.github.mrandrey24.clean.architecture.domain.entities.User;

import java.util.List;

public interface IUserService {
    Long save(User user);
    List<User> findAll();
    User findById(Long id);
    void deleteById(Long id);
    void updateUser(User user);


}
