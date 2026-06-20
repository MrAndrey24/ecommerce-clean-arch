package io.github.mrandrey24.clean.architecture.infrastruture.persistence.repository;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import io.github.mrandrey24.clean.architecture.infrastruture.persistence.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepositoryJpa extends JpaRepository<CategoryEntity, Long> {
    Optional<CategoryEntity> findByName(String name);
    void save(Category category);
}
