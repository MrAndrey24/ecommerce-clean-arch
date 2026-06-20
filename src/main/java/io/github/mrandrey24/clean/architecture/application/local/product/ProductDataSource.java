package io.github.mrandrey24.clean.architecture.application.local.product;

import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductDataSource {

    private final IProductDataSource repository;

    public ProductDataSource(IProductDataSource repository) {
        this.repository = repository;
    }

    public Long createProduct(Product product) {
        if (repository.findByName(product.getName()).isPresent()) {
            throw new IllegalArgumentException("Product with name " + product.getName() + "already exists");

        }
        repository.save(product);
        return product.getId();
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(Long id) {
        Optional<Product> product = repository.findById(id);
        return product.orElse(null);
    }

    public void updateProduct(Product product) {
        repository.save(product);
    }

    public void deleteProductById(Long id) {
        repository.deleteById(id);
    }

    public boolean existsProducts() {
        return repository.count() != 0;
    }

    public Product findByName(String name) {
        Optional<Product> product = repository.findByName(name);
        return product.orElse(null);
    }

}
