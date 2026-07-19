package io.github.mrandrey24.clean.architecture.infrastruture.dto.product;

public record ProductRequest(
        String name,
        Double price,
        String description,
        Integer stock,
        Long categoryId
) {
}
