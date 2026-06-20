package io.github.mrandrey24.clean.architecture.application.repository.category;

import io.github.mrandrey24.clean.architecture.application.local.category.CategoryDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryRepository implements ICategoryRepository{

    private final CategoryDataSource dataSource;

    public CategoryRepository(CategoryDataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Long save(Category category) {
        return dataSource.createCategory(category);
    }

    @Override
    public Optional<Category> findByName(String name) {
        return Optional.ofNullable(dataSource.findByName(name));
    }

    @Override
    public List<Category> findAll() {
        return dataSource.getAllCategories();
    }

    @Override
    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(dataSource.getCategoryById(id));
    }

    @Override
    public void updateCategory(Category category) {
        dataSource.updateCategory(category);
    }

    @Override
    public void deleteById(Long id) {
        dataSource.deleteCategoryById(id);
    }
}
