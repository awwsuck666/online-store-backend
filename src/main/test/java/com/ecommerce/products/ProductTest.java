package com.ecommerce.products;

import com.ecommerce.discounts.PercentageDiscount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testPriceWithDiscount() {
        Category electronics = new Category("Electronics");
        PhysicalProduct laptop = new PhysicalProduct("LAP101", "Gaming Laptop", 1500.0, electronics, 2.5);
        PercentageDiscount discount = new PercentageDiscount(10);
        laptop.applyDiscount(discount);
        assertEquals(1350.0, laptop.getPrice(), 0.001);
    }

    @Test
    void testProductEqualityById() {
        Category category = new Category("Books");
        PhysicalProduct product1 = new PhysicalProduct("BOOK01", "Book 1", 20.0, category, 1.0);
        PhysicalProduct product2 = new PhysicalProduct("BOOK01", "Book 2", 25.0, category, 1.5);

        assertEquals(product1, product2);
    }
}