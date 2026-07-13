package io.github.mrandrey24.clean.architecture.infrastruture.dto.product;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;

public record ProductResponse(
        Long id,
        String name,
        Double price,
        String description,
        Category category
) {
}
