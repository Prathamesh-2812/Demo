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

public class OnlineShoppingActivity extends AppCompatActivity {
    private Button btnPlaceOrder;

    private CheckBox cbProductShoes, cbProductWatch, cbProductBag, cbProductHeadphones;
    private RadioGroup rgPaymentMethod;

    private TextView tvOrderSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online_shopping);

        cbProductShoes = findViewById(R.id.cbProductShoes);
        cbProductWatch = findViewById(R.id.cbProductWatch);
        cbProductBag = findViewById(R.id.cbProductBag);
        cbProductHeadphones = findViewById(R.id.cbProductHeadphones);
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        tvOrderSummary = findViewById(R.id.tvOrderSummary);


        btnPlaceOrder.setOnClickListener(v -> {
            ArrayList<String> items = new ArrayList<>();
            int total = 0;

            if (cbProductShoes.isChecked()) {
                items.add("Running Shoes (â‚¹1500)");
                total += 1500;
            }
            if (cbProductWatch.isChecked()) {
                items.add("Smart Watch (â‚¹2000)");
                total += 2000;
            }
            if (cbProductBag.isChecked()) {
                items.add("Backpack (â‚¹800)");
                total += 800;
            }
            if (cbProductHeadphones.isChecked()) {
                items.add("Wireless Headphones (â‚¹1200)");
                total += 1200;
            }

            if (items.isEmpty()) {
                Toast.makeText(this, "Please select at least one product", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedPay = rgPaymentMethod.getCheckedRadioButtonId();
            if (checkedPay == -1) {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedPay);
            String payment = rb.getText().toString();

            StringBuilder sb = new StringBuilder();
            sb.append("=== Order Summary ===\n\n");
            sb.append("Products Ordered:\n");
            for (String item : items) {
                sb.append("â€¢ ").append(item).append("\n");
            }
            sb.append("\nPayment Mode: ").append(payment).append("\n");
            sb.append("Total Amount: â‚¹").append(total);

            tvOrderSummary.setText(sb.toString());
            tvOrderSummary.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_SHORT).show();
        });

    }
}

