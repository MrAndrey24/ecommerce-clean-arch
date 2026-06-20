package io.github.mrandrey24.clean.architecture.application.local.role;

import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleDataSource {

    private final IRoleDataSource repository;

    public RoleDataSource(IRoleDataSource repository) {
        this.repository = repository;
    }

    public Role createRole(Role role) {
        repository.save(role);

        return role;
    }

    public Role findRoleByName(RoleEnum name) {
        Optional<Role> role = repository.findByName(name);
        return role.orElse(null);
    }
}
