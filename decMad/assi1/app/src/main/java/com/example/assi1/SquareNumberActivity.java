package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SquareNumberActivity extends AppCompatActivity {
    private Button btnCalculateSquare;

    private EditText etSquareNum;

    private TextView tvSquareResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_square_number);

        etSquareNum = findViewById(R.id.etSquareNum);
        btnCalculateSquare = findViewById(R.id.btnCalculateSquare);
        tvSquareResult = findViewById(R.id.tvSquareResult);


        btnCalculateSquare.setOnClickListener(v -> {
            String input = etSquareNum.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a number", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double num = Double.parseDouble(input);
                double square = num * num;
                tvSquareResult.setText("Square of " + num + " = " + square);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

