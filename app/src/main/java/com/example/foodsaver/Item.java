package com.example.foodsaver;

public class Item {
    public String name;
    public String food_type;
    public String expiry_date;

    public Item() {
    }

    public Item(String name, String food_type, String expiry_date) {
        this.name = name;
        this.food_type = food_type;
        this.expiry_date = expiry_date;
    }
}
