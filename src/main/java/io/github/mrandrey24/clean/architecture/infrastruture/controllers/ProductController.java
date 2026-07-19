package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.product.IProductRepository;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.common.GenericResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.product.ProductRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.product.ProductResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.ProductMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/products")
public class ProductController {

    private final IProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductController(IProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }


    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> getAllProducts() {
        List<ProductResponse> products = productMapper.toDTOList(productRepository.findAll());
        return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(products));
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> createProduct(@RequestBody ProductRequest newProductRequest) {
        try {
            var product = productMapper.toEntity(newProductRequest);
            productRepository.save(product);
            return ResponseEntity.status(HttpStatus.CREATED).body(new GenericResponse("Product created successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> updateProduct(@PathVariable Long id, @RequestBody ProductRequest updatedProductRequest) {
        try {
            if (productRepository.findById(id).isPresent()) {
                var updatedProduct = productMapper.updateProduct(updatedProductRequest, id);
                productRepository.updateProduct(updatedProduct);
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("Product updated successfully"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse("Product not found"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> deleteProduct(@PathVariable Long id) {
        try {
            if (productRepository.findById(id).isPresent()) {
                productRepository.deleteById(id);
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("Product deleted successfully"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse("Product not found"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }
}
