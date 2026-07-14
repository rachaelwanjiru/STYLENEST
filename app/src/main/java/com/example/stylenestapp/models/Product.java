package com.example.stylenestapp.models;

public class Product {
    private String name;
    private String price;
    private String category;
    private int imageResource;
    private String imageUrl;

    public Product(String name, String price, String category, int imageResource, String imageUrl) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.imageResource = imageResource;
        this.imageUrl = imageUrl;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getCategory() { return category; }
    public int getImageResource() { return imageResource; }
    public String getImageUrl() { return imageUrl; }
}