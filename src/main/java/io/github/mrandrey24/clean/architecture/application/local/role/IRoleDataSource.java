package io.github.mrandrey24.clean.architecture.application.local.role;

import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IRoleDataSource extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleEnum name);
}
