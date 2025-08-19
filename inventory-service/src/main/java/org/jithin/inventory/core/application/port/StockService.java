package org.jithin.inventory.core.application.port;

import org.jithin.inventory.core.domain.model.Stock;

import java.util.Optional;
import java.util.UUID;

public interface StockService {

    void reserveStock(UUID id, int quantity);
    void addStock(UUID id, int netQuantity);
}
