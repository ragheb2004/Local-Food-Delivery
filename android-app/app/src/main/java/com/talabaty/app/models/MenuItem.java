package com.talabaty.app.models;

public class MenuItem {
    public final String name;
    public final String description;
    public final String emoji;
    public final int price;
    public final int bgRes;

    public MenuItem(String name, String description, String emoji, int price, int bgRes) {
        this.name = name; this.description = description; this.emoji = emoji;
        this.price = price; this.bgRes = bgRes;
    }
}
