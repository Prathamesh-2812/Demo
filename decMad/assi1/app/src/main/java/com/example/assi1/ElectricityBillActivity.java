package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class ElectricityBillActivity extends AppCompatActivity {
    private Button btnCalcBill;

    private EditText etUnits;

    private TextView tvBillResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electricity_bill);

        etUnits = findViewById(R.id.etUnits);
        btnCalcBill = findViewById(R.id.btnCalcBill);
        tvBillResult = findViewById(R.id.tvBillResult);


        btnCalcBill.setOnClickListener(v -> {
            String input = etUnits.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter consumed units", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double units = Double.parseDouble(input);
                double totalBill = 0;

                // Slab 1: First 100 units @ 3.5
                // Slab 2: Next 100 units (101-200) @ 5.0
                // Slab 3: Above 200 units @ 7.5
                if (units <= 100) {
                    totalBill = units * 3.5;
                } else if (units <= 200) {
                    totalBill = (100 * 3.5) + ((units - 100) * 5.0);
                } else {
                    totalBill = (100 * 3.5) + (100 * 5.0) + ((units - 200) * 7.5);
                }

                StringBuilder sb = new StringBuilder();
                sb.append("=== Electricity Bill ===\n\n");
                sb.append(String.format(Locale.getDefault(), "Consumed Units : %.0f\n", units));
                sb.append("Rate Slabs:\n");
                sb.append("â€¢ 1 - 100 units   : â‚¹3.50/unit\n");
                sb.append("â€¢ 101 - 200 units : â‚¹5.00/unit\n");
                sb.append("â€¢ > 200 units     : â‚¹7.50/unit\n\n");
                sb.append(String.format(Locale.getDefault(), "Total Bill Amount : â‚¹%.2f", totalBill));

                tvBillResult.setText(sb.toString());
                tvBillResult.setVisibility(View.VISIBLE);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid unit value", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

