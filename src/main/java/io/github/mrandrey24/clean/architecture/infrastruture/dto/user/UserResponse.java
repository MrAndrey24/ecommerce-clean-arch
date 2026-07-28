package io.github.mrandrey24.clean.architecture.infrastruture.dto.user;

import io.github.mrandrey24.clean.architecture.infrastruture.dto.role.RoleResponse;

import java.util.Date;

public record UserResponse(
        Long id,
        String name,
        String lastname,
        RoleResponse role,
        Date createdAt
) {
}
