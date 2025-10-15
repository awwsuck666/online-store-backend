package com.ecommerce.products;

import com.ecommerce.discounts.DiscountStrategy;
import java.util.Objects;

public abstract class Product {
    protected String id;
    protected String name;
    protected double price;
    protected Category category;

    public Product(String id, String name, double price, Category category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public abstract void applyDiscount(DiscountStrategy discount);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}