package org.jithin.product.catalogue.core.application.service;

import org.jithin.product.catalogue.core.application.port.ProductService;
import org.jithin.product.catalogue.core.domain.models.Product;
import org.jithin.product.catalogue.core.domain.port.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(String name, String description, BigDecimal price) {
        return productRepository.save(
                Product.builder()
                        .id(UUID.randomUUID())
                        .name(name)
                        .description(description)
                        .price(price)
                        .build()
        );
    }

    @Override
    public Optional<Product> getProduct(UUID ID) {
        return productRepository.findProductById(ID);
    }

    @Override
    public void deleteProduct(UUID ID) {
        productRepository.deleteById(ID);
    }
}
