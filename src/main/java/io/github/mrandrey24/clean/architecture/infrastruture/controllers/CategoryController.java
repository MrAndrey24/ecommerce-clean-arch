package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.category.ICategoryRepository;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.CategoryMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
public class CategoryController {

    private final ICategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryController(ICategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'SUPER_ADMIN_ROLE')")
    public List<CategoryResponse> getAllCategory() {
        return categoryMapper.toDTOList(categoryRepository.findAll());
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody @Valid CategoryRequest request) {
        var category = categoryMapper.toEntity(request);
        categoryRepository.save(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryMapper.toDTO(category));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long id, @RequestBody @Valid CategoryRequest request) {
        var existing = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
        categoryMapper.updateEntity(request, existing);
        categoryRepository.updateCategory(existing);
        return ResponseEntity.ok(categoryMapper.toDTO(existing));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        var category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
        categoryRepository.deleteById(category.getId());
        return ResponseEntity.noContent().build();
    }
}
