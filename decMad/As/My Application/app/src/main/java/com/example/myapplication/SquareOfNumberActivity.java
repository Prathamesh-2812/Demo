package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SquareOfNumberActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Square of a Number");
        setContentView(R.layout.activity_square_of_number);

        EditText etNumber = findViewById(R.id.etNumber);
        Button btnSquare = findViewById(R.id.btnSquare);
        TextView tvResult = findViewById(R.id.tvResult);

        btnSquare.setOnClickListener(v -> {
            String s = etNumber.getText().toString().trim();
            if (s.isEmpty()) {
                tvResult.setText("Enter a number");
                return;
            }
            double n = Double.parseDouble(s);
            tvResult.setText("Square: " + (n * n));
        });
    }
}
