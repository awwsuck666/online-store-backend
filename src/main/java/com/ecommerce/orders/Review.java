package com.ecommerce.orders;

public class Review {
    private String productId;
    private int rating;
    private String comment;

    public Review(String productId, int rating, String comment) {
        this.productId = productId;
        this.rating = rating;
        this.comment = comment;
    }
}