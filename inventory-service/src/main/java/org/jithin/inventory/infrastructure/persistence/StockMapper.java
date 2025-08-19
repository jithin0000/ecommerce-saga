package org.jithin.inventory.infrastructure.persistence;

import org.jithin.inventory.core.domain.model.Stock;
import org.springframework.stereotype.Component;

@Component
public class StockMapper {


    public StockEntity toEntity(Stock stock)
    {
        return StockEntity
                .builder()
                .id(stock.getProductId())
                .quantity(stock.getQuantity())
                .build();

    }

    public Stock toDomain(StockEntity entity)
    {
        return Stock
                .builder()
                .productId(entity.getId())
                .quantity(entity.getQuantity())
                .build();
    }
}
