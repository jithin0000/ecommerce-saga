package org.jithin.product.catalogue.core.application.port;

import org.jithin.product.catalogue.core.domain.models.Product;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

/**
 * service that interact with outside world
 */
public interface ProductService {

    Product createProduct(String name, String description, BigDecimal price);
    Optional<Product> getProduct(UUID ID);
    void deleteProduct(UUID ID);
}
