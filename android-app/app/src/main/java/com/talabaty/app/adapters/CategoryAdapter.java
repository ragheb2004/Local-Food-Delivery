package com.talabaty.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.talabaty.app.R;
import com.talabaty.app.models.Category;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.VH> {
    private final List<Category> items;
    public CategoryAdapter(List<Category> items) { this.items = items; }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false));
    }

    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        Category c = items.get(position);
        h.name.setText(c.name);
        h.emoji.setText(c.emoji);
        h.iconBox.setBackgroundResource(c.bgRes);
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        final TextView name, emoji;
        final View iconBox;
        VH(@NonNull View v) {
            super(v);
            name = v.findViewById(R.id.name);
            emoji = v.findViewById(R.id.emoji);
            iconBox = v.findViewById(R.id.iconBox);
        }
    }
}
