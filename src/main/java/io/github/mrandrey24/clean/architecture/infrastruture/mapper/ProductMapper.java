package io.github.mrandrey24.clean.architecture.infrastruture.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import io.github.mrandrey24.clean.architecture.infrastruture.persistence.entity.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product entityToDomain(ProductEntity entity);
    ProductEntity domainToEntity(Product product);
}
