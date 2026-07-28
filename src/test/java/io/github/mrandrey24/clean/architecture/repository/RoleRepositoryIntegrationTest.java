package io.github.mrandrey24.clean.architecture.repository;

import io.github.mrandrey24.clean.architecture.application.local.role.IRoleDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

class RoleRepositoryIntegrationTest extends AbstractRepositoryTest {

    @Autowired
    private IRoleDataSource repository;

    @Test
    void shouldFindByName() {
        var found = repository.findByName(RoleEnum.USER);
        assertTrue(found.isPresent());
    }

    @Test
    void shouldEnforceUniqueName() {
        var role = new Role();
        role.setName(RoleEnum.USER);
        role.setDescription("First");
        try {
            repository.save(role);
        } catch (Exception e) {
            // Role already exists from seeder — expected
        }

        var duplicate = new Role();
        duplicate.setName(RoleEnum.USER);
        duplicate.setDescription("Second");
        assertThrows(Exception.class, () -> repository.save(duplicate));
    }
}
