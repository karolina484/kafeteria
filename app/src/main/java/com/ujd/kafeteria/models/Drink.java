package com.ujd.kafeteria.models;

import java.io.Serializable;

public class Drink implements Serializable {
    private String id;
    private String name;
    private double price;
    private String description;
    private int iconDrawableId;

    public Drink(String id, String name, double price, String description, int iconDrawableId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.iconDrawableId = iconDrawableId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getIconDrawableId() {
        return iconDrawableId;
    }

    public void setIconDrawableId(int iconDrawableId) {
        this.iconDrawableId = iconDrawableId;
    }
}
