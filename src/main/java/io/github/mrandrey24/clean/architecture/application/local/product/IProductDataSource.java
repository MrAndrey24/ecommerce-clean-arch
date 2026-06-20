package io.github.mrandrey24.clean.architecture.application.local.product;

import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IProductDataSource extends JpaRepository<Product, Long> {
    Optional<Product> findByName(String name);
}
