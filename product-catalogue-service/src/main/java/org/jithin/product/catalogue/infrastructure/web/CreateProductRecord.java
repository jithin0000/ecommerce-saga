package org.jithin.product.catalogue.infrastructure.web;

import java.math.BigDecimal;

public record CreateProductRecord(
        String name,
        String description,
        BigDecimal price,
        String imageUrl
) {
}
