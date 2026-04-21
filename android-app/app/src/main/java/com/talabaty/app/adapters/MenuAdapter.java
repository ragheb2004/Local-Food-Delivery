package com.talabaty.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.talabaty.app.R;
import com.talabaty.app.models.MenuItem;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.VH> {

    public interface OnAdd { void add(MenuItem item); }

    private final List<MenuItem> items;
    private final OnAdd onAdd;

    public MenuAdapter(List<MenuItem> items, OnAdd onAdd) {
        this.items = items; this.onAdd = onAdd;
    }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_menu, parent, false));
    }

    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        MenuItem m = items.get(position);
        h.name.setText(m.name);
        h.desc.setText(m.description);
        h.emoji.setText(m.emoji);
        h.imageBox.setBackgroundResource(m.bgRes);
        NumberFormat f = NumberFormat.getNumberInstance(Locale.US);
        h.price.setText(f.format(m.price) + " ل.ل");
        h.addBtn.setOnClickListener(v -> {
            onAdd.add(m);
            Toast.makeText(v.getContext(), R.string.added, Toast.LENGTH_SHORT).show();
        });
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        final TextView name, desc, emoji, price;
        final View imageBox, addBtn;
        VH(@NonNull View v) {
            super(v);
            name = v.findViewById(R.id.name);
            desc = v.findViewById(R.id.desc);
            emoji = v.findViewById(R.id.emoji);
            price = v.findViewById(R.id.price);
            imageBox = v.findViewById(R.id.imageBox);
            addBtn = v.findViewById(R.id.addBtn);
        }
    }
}
