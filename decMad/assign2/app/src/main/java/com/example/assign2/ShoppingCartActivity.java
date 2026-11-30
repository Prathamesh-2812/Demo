package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class ShoppingCartActivity extends AppCompatActivity {

    private TextView tvCartCount;
    private Button btnAddToCart;
    private View rootLayout;
    private int cartCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shopping_cart);

        rootLayout = findViewById(R.id.rootLayout);
        tvCartCount = findViewById(R.id.tvCartCount);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        btnAddToCart.setOnClickListener(v -> {
            cartCount++;
            updateCartText();

            Snackbar.make(rootLayout, "Added Wireless Headphones to cart 🛍️", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", view -> {
                        if (cartCount > 0) {
                            cartCount--;
                            updateCartText();
                            Snackbar.make(rootLayout, "Item removed from cart", Snackbar.LENGTH_SHORT).show();
                        }
                    })
                    .show();
        });
    }

    private void updateCartText() {
        tvCartCount.setText("Cart Items: " + cartCount);
    }
}
