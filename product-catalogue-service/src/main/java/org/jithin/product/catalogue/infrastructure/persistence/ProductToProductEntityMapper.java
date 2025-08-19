package org.jithin.product.catalogue.infrastructure.persistence;

import org.jithin.product.catalogue.core.domain.models.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductToProductEntityMapper {

    public ProductEntity toEntity(Product product)
    {
        return ProductEntity.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .imageUrl(product.getDescription())
                .build();
    }

    public Product toDomain(ProductEntity entity)
    {
        return Product.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .imageUrl(entity.getImageUrl())
                .build();

    }
}
