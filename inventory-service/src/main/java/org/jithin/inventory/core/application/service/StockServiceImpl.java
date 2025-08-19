package org.jithin.inventory.core.application.service;

import jakarta.persistence.EntityNotFoundException;
import org.jithin.inventory.core.application.port.StockService;
import org.jithin.inventory.core.domain.model.Stock;
import org.jithin.inventory.core.domain.port.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class StockServiceImpl  implements StockService {
    private final StockRepository stockRepository;

    public StockServiceImpl(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @Override
    @Transactional
    public void reserveStock(UUID productId, int quantity) {
        Stock stock = stockRepository.findByStockProductId(productId).orElseThrow(
                () -> new EntityNotFoundException("No Stock with this product id")
        );

        stock.decreaseQuantity(quantity);
        stockRepository.save(stock);
    }

    @Override
    @Transactional
    public void addStock(UUID productId, int netQuantity) {
        stockRepository.findByStockProductId(productId)
                .ifPresent(s-> new IllegalStateException("Stock Already Present with this product id "+productId));
        Stock stock = Stock.builder()
                .productId(productId)
                .quantity(netQuantity)
                .build();
        stockRepository.save(stock);
    }
}




















