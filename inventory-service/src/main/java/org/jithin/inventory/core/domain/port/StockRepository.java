package org.jithin.inventory.core.domain.port;

import org.jithin.inventory.core.domain.model.Stock;

import java.util.Optional;
import java.util.UUID;

/**
 * port to outside world
 */
public interface StockRepository {
    Optional<Stock> findByStockProductId(UUID id);
    Stock save(Stock stock);

}
