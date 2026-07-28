package io.github.mrandrey24.clean.architecture.infrastruture.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductRequest(
        @NotBlank String name,
        @NotNull @Positive Double price,
        String description,
        @NotNull @PositiveOrZero Integer stock,
        @NotNull Long categoryId
) {
}
