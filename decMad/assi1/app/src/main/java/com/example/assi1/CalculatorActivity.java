package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CalculatorActivity extends AppCompatActivity {
    private Button btnAdd, btnSubtract, btnMultiply, btnDivide;

    private EditText etCalcNum1, etCalcNum2;

    private TextView tvCalcResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        etCalcNum1 = findViewById(R.id.etCalcNum1);
        etCalcNum2 = findViewById(R.id.etCalcNum2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        tvCalcResult = findViewById(R.id.tvCalcResult);


        btnAdd.setOnClickListener(v -> calculate('+'));
        btnSubtract.setOnClickListener(v -> calculate('-'));
        btnMultiply.setOnClickListener(v -> calculate('*'));
        btnDivide.setOnClickListener(v -> calculate('/'));

    }

    private void calculate(char op) {
        String s1 = etCalcNum1.getText().toString().trim();
        String s2 = etCalcNum2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double n1 = Double.parseDouble(s1);
            double n2 = Double.parseDouble(s2);
            double result = 0;

            switch (op) {
                case '+':
                    result = n1 + n2;
                    tvCalcResult.setText("Result: " + result);
                    break;
                case '-':
                    result = n1 - n2;
                    tvCalcResult.setText("Result: " + result);
                    break;
                case '*':
                    result = n1 * n2;
                    tvCalcResult.setText("Result: " + result);
                    break;
                case '/':
                    if (n2 == 0) {
                        Toast.makeText(this, "Cannot divide by zero!", Toast.LENGTH_SHORT).show();
                        tvCalcResult.setText("Result: Cannot divide by zero");
                    } else {
                        result = n1 / n2;
                        tvCalcResult.setText("Result: " + result);
                    }
                    break;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show();
        }
    }
}

