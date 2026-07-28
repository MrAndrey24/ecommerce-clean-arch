package io.github.mrandrey24.clean.architecture.repository;

import io.github.mrandrey24.clean.architecture.application.local.user.IUserDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@Transactional
class UserRepositoryIntegrationTest extends AbstractRepositoryTest {

    @Autowired
    private IUserDataSource repository;

    @Autowired
    private EntityManager entityManager;

    private Role savedRole;

    @BeforeEach
    void setUp() {
        savedRole = (Role) entityManager
                .createQuery("SELECT r FROM Role r WHERE r.name = :name")
                .setParameter("name", RoleEnum.USER)
                .getSingleResult();
    }

    private User createUser(String email) {
        var user = new User();
        user.setName("John");
        user.setLastname("Doe");
        user.setEmail(email);
        user.setPassword("pwd");
        user.setRole(savedRole);
        return user;
    }

    @Test
    void shouldSaveAndFindById() {
        var saved = repository.save(createUser("john@example.com"));
        assertNotNull(saved.getId());

        var found = repository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("john@example.com", found.get().getEmail());
    }

    @Test
    void shouldFindByEmail() {
        repository.save(createUser("find@example.com"));

        var found = repository.findByEmail("find@example.com");
        assertTrue(found.isPresent());
    }

    @Test
    void shouldReturnEmptyWhenEmailNotFound() {
        assertTrue(repository.findByEmail("nonexistent@example.com").isEmpty());
    }

    @Test
    void shouldFindByName() {
        repository.save(createUser("name@example.com"));
        assertTrue(repository.findByName("John").isPresent());
    }

    @Test
    void shouldDeleteById() {
        var saved = repository.save(createUser("delete@example.com"));
        repository.deleteById(saved.getId());
        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

    @Test
    void shouldEnforceUniqueEmail() {
        repository.save(createUser("unique@example.com"));
        var duplicate = createUser("unique@example.com");
        assertThrows(Exception.class, () -> repository.save(duplicate));
    }
}
