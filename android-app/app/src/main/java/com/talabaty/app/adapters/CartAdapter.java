package com.talabaty.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.talabaty.app.R;
import com.talabaty.app.data.CartManager;
import com.talabaty.app.models.CartItem;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.VH> {

    public interface OnChange { void changed(); }

    private final List<CartItem> items;
    private final OnChange onChange;

    public CartAdapter(List<CartItem> items, OnChange onChange) {
        this.items = items; this.onChange = onChange;
    }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false));
    }

    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        CartItem c = items.get(position);
        h.name.setText(c.item.name);
        h.restaurant.setText(c.restaurantName);
        h.emoji.setText(c.item.emoji);
        h.imageBox.setBackgroundResource(c.item.bgRes);
        h.qty.setText(String.valueOf(c.qty));
        NumberFormat f = NumberFormat.getNumberInstance(Locale.US);
        h.price.setText(f.format(c.item.price * c.qty) + " ل.ل");

        h.plusBtn.setOnClickListener(v -> {
            CartManager.get().increment(h.getAdapterPosition());
            onChange.changed();
        });
        h.minusBtn.setOnClickListener(v -> {
            CartManager.get().decrement(h.getAdapterPosition());
            onChange.changed();
        });
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        final TextView name, restaurant, emoji, qty, price;
        final View imageBox, plusBtn, minusBtn;
        VH(@NonNull View v) {
            super(v);
            name = v.findViewById(R.id.name);
            restaurant = v.findViewById(R.id.restaurant);
            emoji = v.findViewById(R.id.emoji);
            qty = v.findViewById(R.id.qty);
            price = v.findViewById(R.id.price);
            imageBox = v.findViewById(R.id.imageBox);
            plusBtn = v.findViewById(R.id.plusBtn);
            minusBtn = v.findViewById(R.id.minusBtn);
        }
    }
}
