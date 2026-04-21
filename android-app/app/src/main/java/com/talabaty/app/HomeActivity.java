package com.talabaty.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.talabaty.app.adapters.CategoryAdapter;
import com.talabaty.app.adapters.RestaurantAdapter;
import com.talabaty.app.data.CartManager;
import com.talabaty.app.data.SampleData;
import com.talabaty.app.models.Restaurant;

import java.util.List;

public class HomeActivity extends AppCompatActivity {

    public static Restaurant SELECTED;
    private TextView cartBadge;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        RecyclerView catRv = findViewById(R.id.categoriesRv);
        catRv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        catRv.setAdapter(new CategoryAdapter(SampleData.categories()));

        List<Restaurant> restaurants = SampleData.restaurants();
        RecyclerView restRv = findViewById(R.id.restaurantsRv);
        restRv.setLayoutManager(new LinearLayoutManager(this));
        restRv.setNestedScrollingEnabled(false);
        restRv.setAdapter(new RestaurantAdapter(restaurants, r -> {
            SELECTED = r;
            startActivity(new Intent(this, RestaurantActivity.class));
        }));

        cartBadge = findViewById(R.id.cartBadge);
        findViewById(R.id.cartBtn).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));
    }

    @Override protected void onResume() {
        super.onResume();
        int n = CartManager.get().totalQty();
        if (n > 0) {
            cartBadge.setText(String.valueOf(n));
            cartBadge.setVisibility(View.VISIBLE);
        } else {
            cartBadge.setVisibility(View.GONE);
        }
    }
}
