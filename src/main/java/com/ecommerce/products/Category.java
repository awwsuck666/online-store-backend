package com.ecommerce.products;

public class Category {
    private String name;
    private Category parentCategory;

    public Category(String name) {
        this.name = name;
    }

    public void setParentCategory(Category parentCategory) {
        this.parentCategory = parentCategory;
    }
}