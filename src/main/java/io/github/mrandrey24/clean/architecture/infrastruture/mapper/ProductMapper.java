package io.github.mrandrey24.clean.architecture.infrastruture.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.product.ProductRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.product.ProductResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductMapper {

    private final CategoryMapper categoryMapper;

    public ProductMapper(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }


    // DTO to Entity
    public Product toEntity(ProductRequest request) {
        var product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setDescription(request.description());
        product.setStock(request.stock());

        if (request.categoryId() != null) {
            var category = new Category();
            category.setId(request.categoryId());
            product.setCategory(category);
        }

        return product;
    }

    // Entity to DTO
    public ProductResponse toDTO(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getStock(),
                categoryMapper.toDTO(product.getCategory())
        );
    }

    // Update Entity
    public Product updateProduct(ProductRequest request, Long id) {
        var product = toEntity(request);
        product.setId(id);
        return product;
    }

    // List of Entity to List of DTO
    public List<ProductResponse> toDTOList(List<Product> products) {
        return products.stream()
                .map(this::toDTO)
                .toList();
    }
}
