package io.github.mrandrey24.clean.architecture.unit.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.SignUpRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.UserMapper;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.UserMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private UserMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new UserMapperImpl();
    }

    @Test
    void toEntity_fromSignUpRequest_shouldMapAllFields() {
        var request = new SignUpRequest("John", "Doe", "john@example.com", "secret");

        var result = mapper.toEntity(request);

        assertNull(result.getId());
        assertEquals("John", result.getName());
        assertEquals("Doe", result.getLastname());
        assertEquals("john@example.com", result.getEmail());
        assertEquals("secret", result.getPassword());
        assertNull(result.getRole());
    }

    @Test
    void toEntity_fromUserRequest_shouldMapAllFields() {
        var request = new UserRequest("Jane", "Smith", "jane@example.com", "pwd123");

        var result = mapper.toEntity(request);

        assertNull(result.getId());
        assertEquals("Jane", result.getName());
        assertEquals("Smith", result.getLastname());
        assertEquals("jane@example.com", result.getEmail());
        assertEquals("pwd123", result.getPassword());
    }

    @Test
    void toDTO_shouldMapRole() {
        var role = new Role();
        role.setId(1);
        role.setName(RoleEnum.USER);
        var user = new User(1L, "John", "Doe", "john@example.com", "pwd", new Date(), new Date(), role);

        var result = mapper.toDTO(user);

        assertEquals(1L, result.id());
        assertEquals("John", result.name());
        assertEquals("Doe", result.lastname());
        assertNotNull(result.role());
        assertEquals(1, result.role().id());
        assertEquals("USER", result.role().name());
    }

    @Test
    void toDTO_shouldHandleNullRole() {
        var user = new User(1L, "John", "Doe", "john@example.com", "pwd", new Date(), new Date(), null);

        var result = mapper.toDTO(user);

        assertNull(result.role());
    }

    @Test
    void updateEntity_shouldMergeFields() {
        var existing = new User();
        existing.setName("Old");
        existing.setLastname("Old");
        existing.setEmail("old@example.com");
        existing.setPassword("old");
        var request = new UserRequest("New", "New", "new@example.com", "new");

        mapper.updateEntity(request, existing);

        assertEquals("New", existing.getName());
        assertEquals("New", existing.getLastname());
        assertEquals("new@example.com", existing.getEmail());
        assertEquals("new", existing.getPassword());
    }

    @Test
    void toDTOList_shouldMapAllItems() {
        var u1 = new User();
        u1.setId(1L);
        u1.setName("A");
        var u2 = new User();
        u2.setId(2L);
        u2.setName("B");

        var result = mapper.toDTOList(List.of(u1, u2));

        assertEquals(2, result.size());
        assertEquals("A", result.getFirst().name());
    }

    @Test
    void toDTOList_shouldReturnEmptyListForEmptyInput() {
        var result = mapper.toDTOList(List.of());
        assertTrue(result.isEmpty());
    }
}
