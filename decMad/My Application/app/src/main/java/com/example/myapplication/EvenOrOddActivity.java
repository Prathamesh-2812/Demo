package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class EvenOrOddActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Even or Odd");
        setContentView(R.layout.activity_even_or_odd);

        EditText etNumber = findViewById(R.id.etNumber);
        Button btnCheck = findViewById(R.id.btnCheck);
        TextView tvResult = findViewById(R.id.tvResult);

        btnCheck.setOnClickListener(v -> {
            String s = etNumber.getText().toString().trim();
            if (s.isEmpty()) {
                tvResult.setText("Enter an integer");
                return;
            }
            int num = Integer.parseInt(s);
            tvResult.setText(num + " is " + (num % 2 == 0 ? "Even" : "Odd"));
        });
    }
}
