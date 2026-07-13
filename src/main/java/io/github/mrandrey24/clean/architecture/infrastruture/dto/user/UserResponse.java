package io.github.mrandrey24.clean.architecture.infrastruture.dto.user;

import io.github.mrandrey24.clean.architecture.domain.entities.Role;

import java.util.Date;

public record UserResponse(
        Long id,
        String name,
        String lastname,
        Role role,
        Date createdAt
) {
}
