package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class SimpleInterestActivity extends AppCompatActivity {
    private Button btnCalcInterest;

    private EditText etPrincipal, etRate, etTime;

    private TextView tvInterestResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple_interest);

        etPrincipal = findViewById(R.id.etPrincipal);
        etRate = findViewById(R.id.etRate);
        etTime = findViewById(R.id.etTime);
        btnCalcInterest = findViewById(R.id.btnCalcInterest);
        tvInterestResult = findViewById(R.id.tvInterestResult);


        btnCalcInterest.setOnClickListener(v -> {
            String pStr = etPrincipal.getText().toString().trim();
            String rStr = etRate.getText().toString().trim();
            String tStr = etTime.getText().toString().trim();

            if (pStr.isEmpty() || rStr.isEmpty() || tStr.isEmpty()) {
                Toast.makeText(this, "Please enter Principal, Rate and Time", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double p = Double.parseDouble(pStr);
                double r = Double.parseDouble(rStr);
                double t = Double.parseDouble(tStr);

                double si = (p * r * t) / 100.0;
                double total = p + si;

                StringBuilder sb = new StringBuilder();
                sb.append("=== Simple Interest Summary ===\n\n");
                sb.append(String.format(Locale.getDefault(), "Principal Amount (P) : â‚¹%.2f\n", p));
                sb.append(String.format(Locale.getDefault(), "Rate of Interest (R) : %.2f %% per year\n", r));
                sb.append(String.format(Locale.getDefault(), "Time Period (T)      : %.1f years\n\n", t));
                sb.append(String.format(Locale.getDefault(), "Simple Interest (SI) : â‚¹%.2f\n", si));
                sb.append(String.format(Locale.getDefault(), "Total Amount (P + SI): â‚¹%.2f", total));

                tvInterestResult.setText(sb.toString());
                tvInterestResult.setVisibility(View.VISIBLE);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number input", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

