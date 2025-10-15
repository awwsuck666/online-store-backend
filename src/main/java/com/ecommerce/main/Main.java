package com.ecommerce.main;

import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.discounts.PercentageDiscount;
import com.ecommerce.inventory.InsufficientStockException;
import com.ecommerce.inventory.Inventory;
import com.ecommerce.orders.Order;
import com.ecommerce.orders.OrderStatus;
import com.ecommerce.products.Category;
import com.ecommerce.products.PhysicalProduct;

public class Main {
    public static void main(String[] args) {
        Category electronics = new Category("Electronics");

        PhysicalProduct laptop = new PhysicalProduct("LAP101", "Gaming Laptop", 1500.0, electronics, 2.5);

        Inventory inventory = new Inventory();
        inventory.addStock(laptop.getId(), 5);

        ShoppingCart cart = new ShoppingCart();

        try {
            if (inventory.isAvailable(laptop.getId(), 1)) {
                cart.addProduct(laptop);
                System.out.println("Laptop added to cart.");
                inventory.removeStock(laptop.getId(), 1);
            } else {
                System.out.println("Sorry, laptop is out of stock.");
            }
        } catch (InsufficientStockException e) {
            System.out.println(e.getMessage());
        }

        PercentageDiscount tenPercentOff = new PercentageDiscount(10);
        laptop.applyDiscount(tenPercentOff);

        double finalPrice = cart.calculateTotal();
        System.out.println("Final price with discount: $" + finalPrice);

        Order order = new Order(cart.getItems(), finalPrice);
        System.out.println("Order created with ID: " + order.getOrderId());
        order.setStatus(OrderStatus.SHIPPED);
        System.out.println("Order status updated to: " + order.getStatus());
    }
}