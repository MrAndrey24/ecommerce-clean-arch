package io.github.mrandrey24.clean.architecture.infrastruture.dto.category;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequest(
        @NotBlank String name,
        String description
) {
}
