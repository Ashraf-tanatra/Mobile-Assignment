package com.example.firstassignment;

public class Monitors {
    private String id;
    private String name;
    private String description;
    private double price;
    private String rating;

    public Monitors(String id,String name, String description, double price, String rating) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.rating = rating;
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public double getPrice() {
        return price;
    }
    public String getRating() {
        return rating;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setRating(String rating) {
        this.rating = rating;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }




}
