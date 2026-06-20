package io.github.mrandrey24.clean.architecture.domain.service;

import io.github.mrandrey24.clean.architecture.domain.entities.Product;

import java.util.List;


public interface IProductService {
    Long createProduct(Product product);
    List<Product> getAllProducts();
    Product get(Long id);
    void updateProduct(Product product);
    void deleteProductById(Long id);
}
