package io.github.mrandrey24.clean.architecture.infrastruture.dto.auth;

public record SignUpRequest(
        String name,
        String lastname,
        String email,
        String password
) {
}
