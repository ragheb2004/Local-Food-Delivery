package com.talabaty.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.talabaty.app.adapters.MenuAdapter;
import com.talabaty.app.data.CartManager;
import com.talabaty.app.models.Restaurant;

import java.text.NumberFormat;
import java.util.Locale;

public class RestaurantActivity extends AppCompatActivity {

    private View viewCartBar;
    private TextView cartCount, cartTotal;
    private Restaurant restaurant;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant);

        restaurant = HomeActivity.SELECTED;
        if (restaurant == null) { finish(); return; }

        ((TextView) findViewById(R.id.name)).setText(restaurant.name);
        ((TextView) findViewById(R.id.tagline)).setText(restaurant.tagline);
        ((TextView) findViewById(R.id.heroEmoji)).setText(restaurant.emoji);
        ((TextView) findViewById(R.id.rating)).setText(String.valueOf(restaurant.rating));
        ((TextView) findViewById(R.id.time)).setText(restaurant.deliveryMinutes + " دقيقة");
        ((TextView) findViewById(R.id.distance)).setText(restaurant.distanceKm + " كم");
        findViewById(R.id.heroBox).setBackgroundResource(restaurant.bgRes);
        if (!restaurant.freeDelivery) findViewById(R.id.freeTag).setVisibility(View.GONE);

        findViewById(R.id.backBtn).setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.menuRv);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new MenuAdapter(restaurant.menu, item -> {
            CartManager.get().add(item, restaurant.name);
            updateBar();
        }));

        viewCartBar = findViewById(R.id.viewCartBar);
        cartCount = findViewById(R.id.cartCount);
        cartTotal = findViewById(R.id.cartTotal);
        viewCartBar.setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        updateBar();
    }

    @Override protected void onResume() { super.onResume(); updateBar(); }

    private void updateBar() {
        int qty = CartManager.get().totalQty();
        if (qty == 0) { viewCartBar.setVisibility(View.GONE); return; }
        viewCartBar.setVisibility(View.VISIBLE);
        cartCount.setText(String.valueOf(qty));
        NumberFormat f = NumberFormat.getNumberInstance(Locale.US);
        cartTotal.setText(f.format(CartManager.get().subtotal()) + " ل.ل");
    }
}
