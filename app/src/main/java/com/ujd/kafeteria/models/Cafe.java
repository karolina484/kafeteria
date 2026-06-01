package com.ujd.kafeteria.models;

import java.io.Serializable;
import java.util.List;

public class Cafe implements Serializable {
    private String id;
    private String name;
    private String description;
    private List<Drink> drinks;
    private List<Snack> snacks;
    private Location location;
    private int logoDrawableId;

    public Cafe(String id, String name, String description, List<Drink> drinks, List<Snack> snacks, Location location, int logoDrawableId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.drinks = drinks;
        this.snacks = snacks;
        this.location = location;
        this.logoDrawableId = logoDrawableId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = drinks;
    }

    public List<Snack> getSnacks() {
        return snacks;
    }

    public void setSnacks(List<Snack> snacks) {
        this.snacks = snacks;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public int getLogoDrawableId() {
        return logoDrawableId;
    }

    public void setLogoDrawableId(int logoDrawableId) {
        this.logoDrawableId = logoDrawableId;
    }
}
