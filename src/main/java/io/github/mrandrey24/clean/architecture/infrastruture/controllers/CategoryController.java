package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.category.ICategoryRepository;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.category.CategoryRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.common.GenericResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.CategoryMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<GenericResponse> getAllCategory() {
        var categories = categoryMapper.toDTOList(categoryRepository.findAll());
        return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(categories));
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> createCategory(@RequestBody CategoryRequest request) {
        try {
            var category = categoryMapper.toEntity(request);
            categoryRepository.save(category);
            return ResponseEntity.status(HttpStatus.CREATED).body(new GenericResponse("Category created successfully"));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> updateCategory(@PathVariable Long id, @RequestBody CategoryRequest updatedRequest) {
        try {
            var category = categoryRepository.findById(id);
            if (category.isPresent()) {
                var updatedCategory = categoryMapper.updateCategory(updatedRequest, id);
                categoryRepository.updateCategory(updatedCategory);
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("Category updated successfully"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse("Category not found"));
            }
        }catch (Exception _){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse("An unexpected error occurred"));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> deleteCategory(@PathVariable Long id) {
        try {
            var category = categoryRepository.findById(id);
            if (category.isPresent()) {
                categoryRepository.deleteById(id);
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("Category deleted successfully"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse("Category not found"));
            }
        }catch (Exception _){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse("An unexpected error ocurred"));
        }
    }
}
