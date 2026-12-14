package com.shop.inventory;

import java.util.Optional;

/** Persistence port for stock items. */
public interface StockRepository {

    Optional<StockItem> findBySku(String sku);

    void save(StockItem item);
}
