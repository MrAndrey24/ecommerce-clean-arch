package io.github.mrandrey24.clean.architecture.domain.service;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;

import java.util.List;

public interface ICategoryService {
    Long createCategory(Category category);
    List<Category> getAllCategories();
    Category get(Long id);
    void updateCategory(Category category);
    void deleteCategoryById(Long id);
}
