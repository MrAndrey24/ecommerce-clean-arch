package io.github.mrandrey24.clean.architecture.infrastruture.dto.auth;

import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserResponse;

public record LoginResponse(
        String token,
        UserResponse authUser,
        long expiresIn
) {
}
