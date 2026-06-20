package io.github.mrandrey24.clean.architecture.application.repository.role;

import io.github.mrandrey24.clean.architecture.application.local.role.RoleDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleRepository implements IRoleRepository{

    private final RoleDataSource dataSource;

    public RoleRepository(RoleDataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Role save(Role role) {
        return dataSource.createRole(role);
    }

    @Override
    public Optional<Role> findByName(RoleEnum name) {
        return Optional.ofNullable(dataSource.findRoleByName(name));
    }
}
