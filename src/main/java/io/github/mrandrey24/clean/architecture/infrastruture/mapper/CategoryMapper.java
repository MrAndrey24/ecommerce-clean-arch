package io.github.mrandrey24.clean.architecture.infrastruture.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryMapper {

    // DTO to Entity
    public Category toEntity(CategoryRequest request) {
        var category = new Category();
        category.setName(request.name());
        category.setDescription(request.description());

        return category;
    }

    // Entity to DTO
    public CategoryResponse toDTO(Category category) {

        return new CategoryResponse(
                category.getName(),
                category.getDescription()
        );
    }


    public Category updateCategory(CategoryRequest request, Long id) {
        var category = new Category();
        category.setId(id);
        category.setName(request.name());
        category.setDescription(request.description());

        return category;
    }

    // Entity to DTO list of Response DTO
    public List<CategoryResponse> toDTOList(List<Category> categories) {
        return categories.stream()
                .map(this::toDTO)
                .toList();
    }
}
