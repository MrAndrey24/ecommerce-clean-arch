package io.github.mrandrey24.clean.architecture.unit.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.CategoryMapper;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.CategoryMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CategoryMapperTest {

    private CategoryMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new CategoryMapperImpl();
    }

    @Test
    void toEntity_shouldMapAllFields() {
        var request = new CategoryRequest("Electronics", "Electronic items");

        var result = mapper.toEntity(request);

        assertNull(result.getId());
        assertEquals("Electronics", result.getName());
        assertEquals("Electronic items", result.getDescription());
    }

    @Test
    void toEntity_shouldHandleNullDescription() {
        var request = new CategoryRequest("Books", null);

        var result = mapper.toEntity(request);

        assertNull(result.getId());
        assertEquals("Books", result.getName());
        assertNull(result.getDescription());
    }

    @Test
    void toDTO_shouldMapAllFields() {
        var category = new Category("Clothing", "Clothing items");
        category.setId(1L);

        var result = mapper.toDTO(category);

        assertEquals(1L, result.id());
        assertEquals("Clothing", result.name());
        assertEquals("Clothing items", result.description());
    }

    @Test
    void toDTO_shouldHandleNullDescription() {
        var category = new Category("Accessories", null);
        category.setId(2L);

        var result = mapper.toDTO(category);

        assertEquals(2L, result.id());
        assertEquals("Accessories", result.name());
        assertNull(result.description());
    }

    @Test
    void updateEntity_shouldMergeFields() {
        var existing = new Category("Old Name", "Old Description");
        existing.setId(1L);
        var request = new CategoryRequest("New Name", "New Description");

        mapper.updateEntity(request, existing);

        assertEquals(1L, existing.getId());
        assertEquals("New Name", existing.getName());
        assertEquals("New Description", existing.getDescription());
    }

    @Test
    void toDTOList_shouldMapAllItems() {
        var cat1 = new Category("A", "Desc A");
        cat1.setId(1L);
        var cat2 = new Category("B", "Desc B");
        cat2.setId(2L);

        var result = mapper.toDTOList(List.of(cat1, cat2));

        assertEquals(2, result.size());
        assertEquals("A", result.getFirst().name());
        assertEquals("B", result.get(1).name());
    }

    @Test
    void toDTOList_shouldReturnEmptyListForEmptyInput() {
        var result = mapper.toDTOList(List.of());
        assertTrue(result.isEmpty());
    }
}
