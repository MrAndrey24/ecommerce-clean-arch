package io.github.mrandrey24.clean.architecture.infrastruture.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.product.ProductRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.product.ProductResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", uses = CategoryMapper.class)
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", source = "categoryId", qualifiedByName = "mapCategoryId")
    Product toEntity(ProductRequest request);

    ProductResponse toDTO(Product product);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", source = "categoryId", qualifiedByName = "mapCategoryId")
    void updateEntity(ProductRequest request, @MappingTarget Product existing);

    List<ProductResponse> toDTOList(List<Product> products);

    @Named("mapCategoryId")
    default Category mapCategoryId(Long categoryId) {
        if (categoryId == null) return null;
        var category = new Category();
        category.setId(categoryId);
        return category;
    }
}
