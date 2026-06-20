package io.github.mrandrey24.clean.architecture.application.repository.product;

import io.github.mrandrey24.clean.architecture.domain.entities.Product;

import java.util.List;
import java.util.Optional;

public interface IProductRepository {
    Long save(Product product);
    Optional<Product> findByName(String name);
    List<Product> findAll();
    Optional<Product> findById(Long id);
    void updateProduct(Product product);
    void deleteById(Long id);
    boolean existsProducts();
}
