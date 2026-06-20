package io.github.mrandrey24.clean.architecture.infrastruture.persistence.adapter;

import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import io.github.mrandrey24.clean.architecture.application.repository.role.IRoleRepository;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.RoleMapper;
import io.github.mrandrey24.clean.architecture.infrastruture.persistence.repository.RoleRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class RoleRepositoryImpl implements IRoleRepository {

    private final RoleRepositoryJpa repository;
    private final RoleMapper mapper;

    public RoleRepositoryImpl(RoleRepositoryJpa repository, RoleMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Role save(Role role) {
        var entity = mapper.domainToEntity(role);
        var savedEntity = repository.save(entity);
        return mapper.entityToDomain(savedEntity);
    }

    @Override
    public Optional<Role> findByName(RoleEnum name) {
        return repository.findByName(name)
                .map(mapper::entityToDomain);
    }
}