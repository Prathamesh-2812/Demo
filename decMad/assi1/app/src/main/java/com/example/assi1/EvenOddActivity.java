package com.example.assi1;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EvenOddActivity extends AppCompatActivity {
    private Button btnCheckEvenOdd;

    private EditText etEvenOddNum;

    private TextView tvEvenOddResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_even_odd);

        etEvenOddNum = findViewById(R.id.etEvenOddNum);
        btnCheckEvenOdd = findViewById(R.id.btnCheckEvenOdd);
        tvEvenOddResult = findViewById(R.id.tvEvenOddResult);


        btnCheckEvenOdd.setOnClickListener(v -> {
            String input = etEvenOddNum.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter an integer", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                long num = Long.parseLong(input);
                if (num % 2 == 0) {
                    tvEvenOddResult.setText(num + " is an EVEN number.");
                    tvEvenOddResult.setTextColor(Color.parseColor("#2E7D32"));
                } else {
                    tvEvenOddResult.setText(num + " is an ODD number.");
                    tvEvenOddResult.setTextColor(Color.parseColor("#E65100"));
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid integer", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

