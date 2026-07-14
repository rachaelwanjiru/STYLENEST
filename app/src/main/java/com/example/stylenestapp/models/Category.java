package com.example.stylenestapp.models;

public class Category {
    private String name;
    private int iconResource;
    private String imageUrl;

    public Category(String name, int iconResource, String imageUrl) {
        this.name = name;
        this.iconResource = iconResource;
        this.imageUrl = imageUrl;
    }

    public String getName() { return name; }
    public int getIconResource() { return iconResource; }
    public String getImageUrl() { return imageUrl; }
}