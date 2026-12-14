package com.shop.inventory;

/** Computes stock status and applies stock movements. */
public class InventoryService {

    private static final int LOW_STOCK_THRESHOLD = 5;

    private final StockRepository repository;

    public InventoryService(StockRepository repository) {
        this.repository = repository;
    }

    public StockStatus statusOf(String sku) {
        return repository.findBySku(sku)
                .map(item -> item.getQuantity() <= 0 ? StockStatus.OUT_OF_STOCK
                        : item.getQuantity() <= LOW_STOCK_THRESHOLD ? StockStatus.LOW_STOCK
                        : StockStatus.IN_STOCK)
                .orElse(StockStatus.OUT_OF_STOCK);
    }
}
