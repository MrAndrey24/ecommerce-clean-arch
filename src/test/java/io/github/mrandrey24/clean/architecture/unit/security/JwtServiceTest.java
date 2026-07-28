package io.github.mrandrey24.clean.architecture.unit.security;

import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import io.github.mrandrey24.clean.architecture.infrastruture.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        ReflectionTestUtils.setField(jwtService, "secretKey",
                "3cfa76ef14937c1c0ea519f8fc057a80fcd04a7420f8e8bcd0a7567c272e007b");
        ReflectionTestUtils.setField(jwtService, "jwtExpiration", 3600000L);
    }

    private UserDetails createUserDetails() {
        var role = new Role();
        role.setId(1);
        role.setName(RoleEnum.USER);
        return new User(1L, "John", "Doe", "john@example.com", "pwd", new Date(), new Date(), role);
    }

    @Test
    void generateToken_shouldCreateValidToken() {
        var user = createUserDetails();

        var token = jwtService.generateToken(user);

        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    void extractUsername_shouldReturnEmail() {
        var user = createUserDetails();
        var token = jwtService.generateToken(user);

        var username = jwtService.extractUsername(token);

        assertEquals("john@example.com", username);
    }

    @Test
    void isTokenValid_shouldReturnTrueForValidToken() {
        var user = createUserDetails();
        var token = jwtService.generateToken(user);

        assertTrue(jwtService.isTokenValid(token, user));
    }

    @Test
    void isTokenValid_shouldReturnFalseForWrongUser() {
        var user = createUserDetails();
        var other = new User(2L, "Jane", "Smith", "jane@example.com", "pwd", new Date(), new Date(), new Role());
        var token = jwtService.generateToken(user);

        assertFalse(jwtService.isTokenValid(token, other));
    }

    @Test
    void getExpirationTime_shouldReturnConfiguredValue() {
        assertEquals(3600000L, jwtService.getExpirationTime());
    }
}
