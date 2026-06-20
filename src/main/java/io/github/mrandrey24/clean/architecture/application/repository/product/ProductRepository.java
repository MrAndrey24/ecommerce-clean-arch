package io.github.mrandrey24.clean.architecture.application.repository.product;

import io.github.mrandrey24.clean.architecture.application.local.product.ProductDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductRepository implements IProductRepository{

    private final ProductDataSource dataSource;

    public ProductRepository(ProductDataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Long save(Product product) {
        return dataSource.createProduct(product);
    }

    @Override
    public Optional<Product> findByName(String name) {
        return Optional.ofNullable(dataSource.findByName(name));
    }

    @Override
    public List<Product> findAll() {
        return dataSource.getAllProducts();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(dataSource.getProductById(id));
    }

    @Override
    public void updateProduct(Product product) {
        dataSource.updateProduct(product);
    }

    @Override
    public void deleteById(Long id) {
        dataSource.deleteProductById(id);
    }

    @Override
    public boolean existsProducts() {
        return dataSource.existsProducts();
    }
}
