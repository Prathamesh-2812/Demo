package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductImageViewerActivity extends AppCompatActivity {

    private ImageView ivProductImage;
    private TextView tvProductName, tvProductPrice, tvProductDetails;
    private Button btnProdPrev, btnProdNext;

    private final int[] productImages = {
            R.drawable.ic_laptop,
            R.drawable.ic_phone,
            R.drawable.ic_headphones,
            R.drawable.ic_watch
    };

    private final String[] productNames = {
            "UltraBook Pro 16\"",
            "Flagship 5G Smartphone",
            "Wireless ANC Headphones",
            "Fitness Smart Watch v2"
    };

    private final String[] productPrices = {
            "Price: ₹89,999",
            "Price: ₹54,999",
            "Price: ₹14,999",
            "Price: ₹8,499"
    };

    private final String[] productSpecs = {
            "Intel Core i7 • 16GB RAM • 1TB SSD • 165Hz IPS Display",
            "6.7\" AMOLED • Snapdragon 8 Gen 3 • 50MP OIS • 5000mAh",
            "40mm Drivers • Active Noise Cancellation • 35-Hour Battery",
            "SpO2 Monitor • AMOLED Display • GPS Tracking • 7-Day Battery"
    };

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_image_viewer);

        ivProductImage = findViewById(R.id.ivProductImage);
        tvProductName = findViewById(R.id.tvProductName);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        tvProductDetails = findViewById(R.id.tvProductDetails);
        btnProdPrev = findViewById(R.id.btnProdPrev);
        btnProdNext = findViewById(R.id.btnProdNext);

        updateProductDisplay();

        btnProdNext.setOnClickListener(v -> {
            if (currentIndex < productImages.length - 1) {
                currentIndex++;
                updateProductDisplay();
            } else {
                Toast.makeText(this, "End of product catalog!", Toast.LENGTH_SHORT).show();
            }
        });

        btnProdPrev.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                updateProductDisplay();
            } else {
                Toast.makeText(this, "You are at the first product!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateProductDisplay() {
        ivProductImage.setImageResource(productImages[currentIndex]);
        tvProductName.setText(productNames[currentIndex]);
        tvProductPrice.setText(productPrices[currentIndex]);
        tvProductDetails.setText(productSpecs[currentIndex]);
        Toast.makeText(this, "Showing: " + productNames[currentIndex], Toast.LENGTH_SHORT).show();
    }
}
