package com.jagriti.itemmanager.model;
/**
 * Represents an item/product in an e-commerce system (e.g., similar to Flipkart products).
 */
public class Item {
    private Long id;
    private String name;
    private String description;
    private double price;

    // Default constructor (needed for JSON deserialization)
    public Item() {
    }

    // Constructor with fields
    public Item(Long id, String name, String description, double price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}