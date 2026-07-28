package io.github.mrandrey24.clean.architecture.unit.exception;

import io.github.mrandrey24.clean.architecture.application.exception.GlobalExceptionHandler;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.BadCredentialsException;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void badCredentialsException_shouldReturn401() {
        var ex = new BadCredentialsException("Bad credentials");
        var result = handler.handleSecurityException(ex);

        assertEquals(401, result.getStatus());
        assertEquals("Bad credentials", result.getDetail());
    }

    @Test
    void accountStatusException_shouldReturn403() {
        var ex = new DisabledException("Account disabled");
        var result = handler.handleSecurityException(ex);

        assertEquals(403, result.getStatus());
    }

    @Test
    void accessDeniedException_shouldReturn403() {
        var ex = new AccessDeniedException("Access denied");
        var result = handler.handleSecurityException(ex);

        assertEquals(403, result.getStatus());
    }

    @Test
    void signatureException_shouldReturn403() {
        var ex = new SignatureException("Invalid signature");
        var result = handler.handleSecurityException(ex);

        assertEquals(403, result.getStatus());
    }

    @Test
    void expiredJwtException_shouldReturn403() {
        var ex = new ExpiredJwtException(null, null, "Token expired");
        var result = handler.handleSecurityException(ex);

        assertEquals(403, result.getStatus());
    }

    @Test
    void genericException_shouldReturn500() {
        var ex = new RuntimeException("Something broke");
        var result = handler.handleSecurityException(ex);

        assertEquals(500, result.getStatus());
        assertEquals("Something broke", result.getDetail());
    }
}
