package com.talabaty.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.talabaty.app.adapters.CartAdapter;
import com.talabaty.app.data.CartManager;

import java.text.NumberFormat;
import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private CartAdapter adapter;
    private TextView subtotal, fee, total;
    private View summary, empty;
    private RecyclerView rv;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        rv = findViewById(R.id.cartRv);
        summary = findViewById(R.id.summary);
        empty = findViewById(R.id.empty);
        subtotal = findViewById(R.id.subtotal);
        fee = findViewById(R.id.fee);
        total = findViewById(R.id.total);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(CartManager.get().getItems(), this::refresh);
        rv.setAdapter(adapter);

        findViewById(R.id.backBtn).setOnClickListener(v -> finish());
        findViewById(R.id.browseBtn).setOnClickListener(v -> finish());
        findViewById(R.id.checkoutBtn).setOnClickListener(v -> {
            if (CartManager.get().getItems().isEmpty()) return;
            CartManager.get().clear();
            startActivity(new Intent(this, OrderConfirmedActivity.class));
            finish();
        });

        refresh();
    }

    private void refresh() {
        boolean isEmpty = CartManager.get().getItems().isEmpty();
        empty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        rv.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        summary.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        adapter.notifyDataSetChanged();

        NumberFormat f = NumberFormat.getNumberInstance(Locale.US);
        int sub = CartManager.get().subtotal();
        subtotal.setText(f.format(sub) + " ل.ل");
        fee.setText("مجاني");
        total.setText(f.format(sub) + " ل.ل");
    }
}
