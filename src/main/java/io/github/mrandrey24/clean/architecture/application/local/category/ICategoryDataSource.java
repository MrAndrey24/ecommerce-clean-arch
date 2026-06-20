package io.github.mrandrey24.clean.architecture.application.local.category;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICategoryDataSource extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
}
