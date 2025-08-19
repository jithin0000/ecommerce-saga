package org.jithin.product.catalogue.infrastructure.persistence;

import org.jithin.product.catalogue.core.domain.models.Product;
import org.jithin.product.catalogue.core.domain.port.ProductRepository;

import java.util.Optional;
import java.util.UUID;

public class ProductRepositoryImpl implements ProductRepository {
    private final ProductJpaRepository productJpaRepository;
    private final ProductToProductEntityMapper productToProductEntityMapper;

    public ProductRepositoryImpl(ProductJpaRepository productJpaRepository, ProductToProductEntityMapper productToProductEntityMapper) {
        this.productJpaRepository = productJpaRepository;
        this.productToProductEntityMapper = productToProductEntityMapper;
    }

    @Override
    public Product save(Product product) {
        ProductEntity productEntity = productToProductEntityMapper.toEntity(product);
        ProductEntity savedProduct = productJpaRepository.save(productEntity);
        return productToProductEntityMapper.toDomain(savedProduct);
    }

    @Override
    public Optional<Product> findProductById(UUID id) {
        return productJpaRepository.findById(id).map(productToProductEntityMapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        productJpaRepository.deleteById(id);
    }
}
