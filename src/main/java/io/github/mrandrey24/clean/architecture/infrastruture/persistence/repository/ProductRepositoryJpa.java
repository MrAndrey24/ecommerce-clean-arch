package io.github.mrandrey24.clean.architecture.infrastruture.persistence.repository;

import io.github.mrandrey24.clean.architecture.infrastruture.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepositoryJpa extends JpaRepository<ProductEntity, Long> {
}
