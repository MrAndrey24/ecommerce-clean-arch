package io.github.mrandrey24.clean.architecture.infrastruture.dto.user;

public record UserRequest(
        String name,
        String lastname,
        String email,
        String password
) {
}
