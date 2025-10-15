package com.ecommerce.discounts;

public interface DiscountStrategy {
    double apply(double originalPrice);
}