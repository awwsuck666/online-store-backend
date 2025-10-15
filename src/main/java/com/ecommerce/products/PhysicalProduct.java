package com.ecommerce.products;

import com.ecommerce.discounts.DiscountStrategy;

public class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct(String id, String name, double price, Category category, double weight) {
        super(id, name, price, category);
        this.weight = weight;
    }

    @Override
    public void applyDiscount(DiscountStrategy discount) {
        this.price = discount.apply(this.price);
    }
}