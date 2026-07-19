package io.github.mrandrey24.clean.architecture.infrastruture.dto.product;

import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryResponse;

public record ProductResponse(
        Long id,
        String name,
        Double price,
        String description,
        Integer stock,
        CategoryResponse category
) {
}
