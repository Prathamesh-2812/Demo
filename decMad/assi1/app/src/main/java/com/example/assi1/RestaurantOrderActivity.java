package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class RestaurantOrderActivity extends AppCompatActivity {
    private Button btnFoodOrder;

    private CheckBox cbPizza, cbBurger, cbPasta, cbColdDrink;
    private RadioGroup rgFoodPayment;

    private TextView tvFoodSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant_order);

        cbPizza = findViewById(R.id.cbPizza);
        cbBurger = findViewById(R.id.cbBurger);
        cbPasta = findViewById(R.id.cbPasta);
        cbColdDrink = findViewById(R.id.cbColdDrink);
        rgFoodPayment = findViewById(R.id.rgFoodPayment);
        btnFoodOrder = findViewById(R.id.btnFoodOrder);
        tvFoodSummary = findViewById(R.id.tvFoodSummary);


        btnFoodOrder.setOnClickListener(v -> {
            ArrayList<String> items = new ArrayList<>();
            int bill = 0;

            if (cbPizza.isChecked()) {
                items.add("Cheese Pizza (â‚¹250)");
                bill += 250;
            }
            if (cbBurger.isChecked()) {
                items.add("Veg Burger (â‚¹120)");
                bill += 120;
            }
            if (cbPasta.isChecked()) {
                items.add("White Sauce Pasta (â‚¹180)");
                bill += 180;
            }
            if (cbColdDrink.isChecked()) {
                items.add("Cold Drink (â‚¹50)");
                bill += 50;
            }

            if (items.isEmpty()) {
                Toast.makeText(this, "Please select at least one item", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedPay = rgFoodPayment.getCheckedRadioButtonId();
            if (checkedPay == -1) {
                Toast.makeText(this, "Please select payment mode", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedPay);
            String paymentMode = rb.getText().toString();

            StringBuilder sb = new StringBuilder();
            sb.append("=== Food Order Summary ===\n\n");
            sb.append("Selected Items:\n");
            for (String item : items) {
                sb.append("â€¢ ").append(item).append("\n");
            }
            sb.append("\nPayment Mode : ").append(paymentMode).append("\n");
            sb.append("Total Amount : â‚¹").append(bill);

            tvFoodSummary.setText(sb.toString());
            tvFoodSummary.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_SHORT).show();
        });

    }
}

