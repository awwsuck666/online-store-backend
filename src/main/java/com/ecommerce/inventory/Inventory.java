package com.ecommerce.inventory;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<String, Integer> stock = new HashMap<>();

    public void addStock(String productId, int quantity) {
        stock.put(productId, stock.getOrDefault(productId, 0) + quantity);
    }

    public void removeStock(String productId, int quantity) throws InsufficientStockException {
        if (!stock.containsKey(productId) || stock.get(productId) < quantity) {
            throw new InsufficientStockException("Not enough stock for product " + productId);
        }
        stock.put(productId, stock.get(productId) - quantity);
    }

    public boolean isAvailable(String productId, int quantity) {
        return stock.getOrDefault(productId, 0) >= quantity;
    }
}