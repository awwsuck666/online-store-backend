package com.ecommerce.cart;

import com.ecommerce.products.Product;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Product> items = new ArrayList<>();

    public List<Product> getItems() {
        return items;
    }

    public void addProduct(Product product) {
        items.add(product);
    }

    public double calculateTotal() {
        return items.stream().mapToDouble(Product::getPrice).sum();
    }
}