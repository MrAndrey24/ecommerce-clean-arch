package io.github.mrandrey24.clean.architecture.infrastruture.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
