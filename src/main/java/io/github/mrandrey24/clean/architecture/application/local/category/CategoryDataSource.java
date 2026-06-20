package io.github.mrandrey24.clean.architecture.application.local.category;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryDataSource {

    private final ICategoryDataSource repository;

    public CategoryDataSource(ICategoryDataSource repository) {
        this.repository = repository;
    }


    public Long createCategory(Category category){
        if (repository.findByName(category.getName()).isPresent()) {
            throw new IllegalArgumentException("Category with name " + category.getName() + " already exists");
        }

        repository.save(category);
        return category.getId();
    }

    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    public Category getCategoryById(Long id) {
        Optional<Category> category = repository.findById(id);
        return category.orElse(null);
    }

    public Category findByName(String name) {
        Optional<Category> category = repository.findByName(name);
        return category.orElse(null);
    }

    public void updateCategory(Category category) {
        repository.save(category);
    }

    public void deleteCategoryById(Long id) {
        repository.deleteById(id);
    }
}
