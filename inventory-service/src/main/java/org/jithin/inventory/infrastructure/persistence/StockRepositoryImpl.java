package org.jithin.inventory.infrastructure.persistence;

import org.jithin.inventory.core.domain.model.Stock;
import org.jithin.inventory.core.domain.port.StockRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class StockRepositoryImpl implements StockRepository {
    private final StockJpaRepository stockJpaRepository;
    private final StockMapper stockMapper;

    public StockRepositoryImpl(StockJpaRepository stockJpaRepository, StockMapper stockMapper) {
        this.stockJpaRepository = stockJpaRepository;
        this.stockMapper = stockMapper;
    }

    @Override
    public Optional<Stock> findByStockProductId(UUID id) {
        return stockJpaRepository.findById(id).map(stockMapper::toDomain);
    }

    @Override
    public Stock save(Stock stock) {
        StockEntity entity = stockMapper.toEntity(stock);
        StockEntity savedEntity = stockJpaRepository.save(entity);
        return stockMapper.toDomain(savedEntity);
    }
}
