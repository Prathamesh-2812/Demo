package com.example.assign4;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 15: Custom Product Details Dialog
 * Creates an application where clicking a Button opens a Custom Dialog
 * containing product image, name, price and description.
 */
public class ProductDetailsDialogActivity extends AppCompatActivity {

    private Button btnViewHeadphones, btnViewLaptop, btnViewWatch;
    private TextView tvProductOrderStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details_dialog);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Product Details Dialog");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnViewHeadphones = findViewById(R.id.btnViewHeadphones);
        btnViewLaptop = findViewById(R.id.btnViewLaptop);
        btnViewWatch = findViewById(R.id.btnViewWatch);
        tvProductOrderStatus = findViewById(R.id.tvProductOrderStatus);

        btnViewHeadphones.setOnClickListener(v -> showProductCustomDialog(
                R.drawable.ic_product_headphones,
                "Wireless Noise-Cancelling Headphones",
                "₹4,999",
                "Over-ear premium Bluetooth 5.3 headphones featuring Active Noise Cancellation (ANC), 40-hour battery life, fast charging, and built-in studio microphones."
        ));

        btnViewLaptop.setOnClickListener(v -> showProductCustomDialog(
                R.drawable.ic_product_laptop,
                "Developer Pro Laptop 16GB",
                "₹64,999",
                "High-performance workstation with Intel Core i7 13th Gen, 16GB DDR5 RAM, 512GB NVMe SSD, 15.6-inch FHD Anti-Glare display, designed for Android app development."
        ));

        btnViewWatch.setOnClickListener(v -> showProductCustomDialog(
                R.drawable.ic_product_watch,
                "Smart Fitness AMOLED Watch",
                "₹2,999",
                "Fitness tracker with 1.43-inch AMOLED Always-On display, continuous heart rate and SpO2 monitor, 100+ sports modes, and 12-day battery backup."
        ));
    }

    private void showProductCustomDialog(int imageResId, String name, String price, String description) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_product_details);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.90),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        ImageView ivDialogProduct = dialog.findViewById(R.id.ivDialogProduct);
        TextView tvDialogProductName = dialog.findViewById(R.id.tvDialogProductName);
        TextView tvDialogProductPrice = dialog.findViewById(R.id.tvDialogProductPrice);
        TextView tvDialogProductDesc = dialog.findViewById(R.id.tvDialogProductDesc);
        Button btnDialogCloseProduct = dialog.findViewById(R.id.btnDialogCloseProduct);
        Button btnDialogOrderProduct = dialog.findViewById(R.id.btnDialogOrderProduct);

        ivDialogProduct.setImageResource(imageResId);
        tvDialogProductName.setText(name);
        tvDialogProductPrice.setText(price);
        tvDialogProductDesc.setText(description);

        btnDialogCloseProduct.setOnClickListener(v -> dialog.dismiss());

        btnDialogOrderProduct.setOnClickListener(v -> {
            dialog.dismiss();
            String orderLog = "ORDER PLACED SUCCESSFULLY!\n" +
                    "------------------------------------\n" +
                    "Product: " + name + "\n" +
                    "Amount: " + price + "\n" +
                    "Order ID: ORD-" + (int)(Math.random() * 900000 + 100000) + "\n" +
                    "Delivery: Express 2-Day Shipping";

            tvProductOrderStatus.setText(orderLog);
            Toast.makeText(ProductDetailsDialogActivity.this, "Order placed for " + name + "!", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
