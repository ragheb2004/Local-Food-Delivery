package com.talabaty.app.data;

import com.talabaty.app.models.CartItem;
import com.talabaty.app.models.MenuItem;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static final CartManager INSTANCE = new CartManager();
    public static CartManager get() { return INSTANCE; }

    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() { return items; }

    public void add(MenuItem item, String restaurantName) {
        for (CartItem c : items) {
            if (c.item == item) { c.qty++; return; }
        }
        items.add(new CartItem(item, restaurantName, 1));
    }

    public void increment(int idx) { items.get(idx).qty++; }
    public void decrement(int idx) {
        CartItem c = items.get(idx);
        if (c.qty > 1) c.qty--;
        else items.remove(idx);
    }

    public int subtotal() {
        int t = 0;
        for (CartItem c : items) t += c.item.price * c.qty;
        return t;
    }

    public int totalQty() {
        int t = 0;
        for (CartItem c : items) t += c.qty;
        return t;
    }

    public void clear() { items.clear(); }
}
