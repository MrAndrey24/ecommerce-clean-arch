package io.github.mrandrey24.clean.architecture.unit.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.product.ProductRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.CategoryMapperImpl;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.ProductMapper;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.ProductMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductMapperTest {

    private ProductMapper mapper;

    @BeforeEach
    void setUp() {
        var impl = new ProductMapperImpl();
        ReflectionTestUtils.setField(impl, "categoryMapper", new CategoryMapperImpl());
        mapper = impl;
    }

    @Test
    void toEntity_shouldMapAllFields() {
        var request = new ProductRequest("Laptop", 999.99, "Gaming laptop", 10, 1L);

        var result = mapper.toEntity(request);

        assertNull(result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals(999.99, result.getPrice());
        assertEquals("Gaming laptop", result.getDescription());
        assertEquals(10, result.getStock());
        assertNotNull(result.getCategory());
        assertEquals(1L, result.getCategory().getId());
    }

    @Test
    void toEntity_shouldHandleNullDescription() {
        var request = new ProductRequest("Mouse", 29.99, null, 50, 1L);

        var result = mapper.toEntity(request);

        assertEquals("Mouse", result.getName());
        assertNull(result.getDescription());
    }

    @Test
    void toDTO_shouldMapAllFields() {
        var category = new Category("Electronics", null);
        category.setId(1L);
        var product = new Product("Laptop", "Gaming laptop", 999.99, 10, category);
        product.setId(42L);

        var result = mapper.toDTO(product);

        assertEquals(42L, result.id());
        assertEquals("Laptop", result.name());
        assertEquals(999.99, result.price());
        assertEquals("Gaming laptop", result.description());
        assertEquals(10, result.stock());
        assertNotNull(result.category());
        assertEquals(1L, result.category().id());
        assertEquals("Electronics", result.category().name());
    }

    @Test
    void updateEntity_shouldMergeNonNullFields() {
        var existing = new Product("Old", "Old Desc", 10.0, 5, null);
        var request = new ProductRequest("New", 20.0, null, 15, 2L);

        mapper.updateEntity(request, existing);

        assertEquals("New", existing.getName());
        assertEquals(20.0, existing.getPrice());
        assertEquals("Old Desc", existing.getDescription());
        assertEquals(15, existing.getStock());
        assertNotNull(existing.getCategory());
        assertEquals(2L, existing.getCategory().getId());
    }

    @Test
    void toDTOList_shouldMapAllItems() {
        var cat = new Category("Cat", null);
        cat.setId(1L);
        var p1 = new Product("A", null, 1.0, 1, cat);
        p1.setId(1L);
        var p2 = new Product("B", null, 2.0, 2, cat);
        p2.setId(2L);

        var result = mapper.toDTOList(List.of(p1, p2));

        assertEquals(2, result.size());
        assertEquals(1L, result.getFirst().id());
        assertEquals(2L, result.get(1).id());
    }

    @Test
    void toDTOList_shouldReturnEmptyListForEmptyInput() {
        var result = mapper.toDTOList(List.of());
        assertTrue(result.isEmpty());
    }
}
