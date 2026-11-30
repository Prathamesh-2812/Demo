package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MaxOfTwoNumbersActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Maximum of Two Numbers");
        setContentView(R.layout.activity_max_of_two_numbers);

        EditText etNum1 = findViewById(R.id.etNum1);
        EditText etNum2 = findViewById(R.id.etNum2);
        Button btnFindMax = findViewById(R.id.btnFindMax);
        TextView tvResult = findViewById(R.id.tvResult);

        btnFindMax.setOnClickListener(v -> {
            String s1 = etNum1.getText().toString().trim();
            String s2 = etNum2.getText().toString().trim();
            if (s1.isEmpty() || s2.isEmpty()) {
                tvResult.setText("Enter both numbers");
                return;
            }
            double a = Double.parseDouble(s1);
            double b = Double.parseDouble(s2);
            double max = Math.max(a, b);
            tvResult.setText("Maximum: " + max);
        });
    }
}
