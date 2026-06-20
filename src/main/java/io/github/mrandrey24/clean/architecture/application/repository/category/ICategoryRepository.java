package io.github.mrandrey24.clean.architecture.application.repository.category;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;

import java.util.List;
import java.util.Optional;

public interface ICategoryRepository {
    Long save(Category category);
    Optional<Category> findByName(String name);
    List<Category> findAll();
    Optional<Category> findById(Long id);
    void updateCategory(Category category);
    void deleteById(Long id);
}
