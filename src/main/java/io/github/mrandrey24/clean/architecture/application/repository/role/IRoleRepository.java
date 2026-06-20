package io.github.mrandrey24.clean.architecture.application.repository.role;

import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;

import java.util.Optional;

public interface IRoleRepository {
    Role save(Role role);
    Optional<Role> findByName(RoleEnum name);
}
