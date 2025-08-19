package org.jithin.product.catalogue.core.domain.port;

import org.jithin.product.catalogue.core.domain.models.Product;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Jithin
 * interface that connect to outer world
 */
public interface ProductRepository {

    Product save(Product product);
    Optional<Product> findProductById(UUID id);
    void deleteById(UUID id);
}
