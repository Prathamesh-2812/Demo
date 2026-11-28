package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductSelectionActivity extends AppCompatActivity {

    private ImageView ivSelectProduct;
    private TextView tvSelProdName, tvSelProdPrice, tvSelProdSpecs;
    private Button btnPickLaptop, btnPickPhone, btnPickHeadphones, btnPickWatch, btnConfirmSelection;

    private String currentProduct = "ZenBook Studio 15";
    private String currentPrice = "₹74,999";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_selection);

        ivSelectProduct = findViewById(R.id.ivSelectProduct);
        tvSelProdName = findViewById(R.id.tvSelProdName);
        tvSelProdPrice = findViewById(R.id.tvSelProdPrice);
        tvSelProdSpecs = findViewById(R.id.tvSelProdSpecs);

        btnPickLaptop = findViewById(R.id.btnPickLaptop);
        btnPickPhone = findViewById(R.id.btnPickPhone);
        btnPickHeadphones = findViewById(R.id.btnPickHeadphones);
        btnPickWatch = findViewById(R.id.btnPickWatch);
        btnConfirmSelection = findViewById(R.id.btnConfirmSelection);

        btnPickLaptop.setOnClickListener(v -> setProduct(
                R.drawable.ic_laptop,
                "ZenBook Studio 15",
                "₹74,999",
                "Category: Laptops • 16GB RAM / 512GB SSD • 2-Year Warranty"
        ));

        btnPickPhone.setOnClickListener(v -> setProduct(
                R.drawable.ic_phone,
                "Pixel Pro 5G",
                "₹69,999",
                "Category: Smartphone • 120Hz OLED • Tensor Chip • 50MP Camera"
        ));

        btnPickHeadphones.setOnClickListener(v -> setProduct(
                R.drawable.ic_headphones,
                "Bose QuietComfort 45",
                "₹19,990",
                "Category: Audio • Noise Cancelling • Spatial Audio • 24hr Playback"
        ));

        btnPickWatch.setOnClickListener(v -> setProduct(
                R.drawable.ic_watch,
                "Galaxy Watch Pro",
                "₹21,499",
                "Category: Wearables • Titanium Case • ECG Sensor • Sapphire Glass"
        ));

        btnConfirmSelection.setOnClickListener(v -> {
            Toast.makeText(this, "Order Confirmed: " + currentProduct + " (" + currentPrice + ")!", Toast.LENGTH_LONG).show();
        });
    }

    private void setProduct(int drawableRes, String name, String price, String specs) {
        currentProduct = name;
        currentPrice = price;
        ivSelectProduct.setImageResource(drawableRes);
        tvSelProdName.setText(name);
        tvSelProdPrice.setText(price);
        tvSelProdSpecs.setText(specs);
        Toast.makeText(this, "Selected: " + name + " (" + price + ")", Toast.LENGTH_SHORT).show();
    }
}
