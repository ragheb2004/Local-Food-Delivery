package com.talabaty.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.talabaty.app.R;
import com.talabaty.app.models.Restaurant;
import java.util.List;

public class RestaurantAdapter extends RecyclerView.Adapter<RestaurantAdapter.VH> {

    public interface OnClick { void click(Restaurant r); }

    private final List<Restaurant> items;
    private final OnClick onClick;

    public RestaurantAdapter(List<Restaurant> items, OnClick onClick) {
        this.items = items; this.onClick = onClick;
    }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_restaurant, parent, false));
    }

    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        Restaurant r = items.get(position);
        h.name.setText(r.name);
        h.tagline.setText(r.tagline);
        h.emoji.setText(r.emoji);
        h.rating.setText(String.valueOf(r.rating));
        h.time.setText(r.deliveryMinutes + " دقيقة");
        h.distance.setText(r.distanceKm + " كم");
        h.imageBox.setBackgroundResource(r.bgRes);
        h.freeTag.setVisibility(r.freeDelivery ? View.VISIBLE : View.GONE);
        h.itemView.setOnClickListener(v -> onClick.click(r));
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        final TextView name, tagline, emoji, rating, time, distance;
        final View imageBox, freeTag;
        VH(@NonNull View v) {
            super(v);
            name = v.findViewById(R.id.name);
            tagline = v.findViewById(R.id.tagline);
            emoji = v.findViewById(R.id.emoji);
            rating = v.findViewById(R.id.rating);
            time = v.findViewById(R.id.time);
            distance = v.findViewById(R.id.distance);
            imageBox = v.findViewById(R.id.imageBox);
            freeTag = v.findViewById(R.id.freeTag);
        }
    }
}
