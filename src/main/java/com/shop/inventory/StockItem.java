package com.shop.inventory;

/**
 * Quantity on hand for one SKU in one warehouse.
 */
public class StockItem {

    private final String sku;
    private int quantity;

    public StockItem(String sku, int quantity) {
        this.sku = sku;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public int getQuantity() {
        return quantity;
    }

    public void adjust(int delta) {
        this.quantity += delta;
    }
}
