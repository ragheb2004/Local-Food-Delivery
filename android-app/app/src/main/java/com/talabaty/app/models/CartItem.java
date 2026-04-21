package com.talabaty.app.models;

public class CartItem {
    public final MenuItem item;
    public final String restaurantName;
    public int qty;
    public CartItem(MenuItem item, String restaurantName, int qty) {
        this.item = item; this.restaurantName = restaurantName; this.qty = qty;
    }
}
