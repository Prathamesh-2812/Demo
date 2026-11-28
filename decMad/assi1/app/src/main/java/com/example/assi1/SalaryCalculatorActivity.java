package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class SalaryCalculatorActivity extends AppCompatActivity {
    private Button btnCalcSalary;

    private EditText etBasicSalary;

    private TextView tvSalaryResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_salary_calculator);

        etBasicSalary = findViewById(R.id.etBasicSalary);
        btnCalcSalary = findViewById(R.id.btnCalcSalary);
        tvSalaryResult = findViewById(R.id.tvSalaryResult);


        btnCalcSalary.setOnClickListener(v -> {
            String input = etBasicSalary.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter Basic Salary", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double basic = Double.parseDouble(input);
                if (basic <= 0) {
                    Toast.makeText(this, "Salary must be greater than 0", Toast.LENGTH_SHORT).show();
                    return;
                }

                // HRA = 20%, DA = 10%
                double hra = basic * 0.20;
                double da = basic * 0.10;
                double totalSalary = basic + hra + da;

                StringBuilder sb = new StringBuilder();
                sb.append("=== Salary Calculation ===\n\n");
                sb.append(String.format(Locale.getDefault(), "Basic Salary : â‚¹%.2f\n", basic));
                sb.append(String.format(Locale.getDefault(), "HRA (20%%)    : â‚¹%.2f\n", hra));
                sb.append(String.format(Locale.getDefault(), "DA (10%%)     : â‚¹%.2f\n\n", da));
                sb.append(String.format(Locale.getDefault(), "Total Salary : â‚¹%.2f", totalSalary));

                tvSalaryResult.setText(sb.toString());
                tvSalaryResult.setVisibility(View.VISIBLE);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid salary input", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

