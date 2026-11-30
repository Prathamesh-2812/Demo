package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayTwoNumbersActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Display Two Numbers");
        setContentView(R.layout.activity_display_two_numbers);

        EditText etNum1 = findViewById(R.id.etNum1);
        EditText etNum2 = findViewById(R.id.etNum2);
        Button btnDisplay = findViewById(R.id.btnDisplay);
        TextView tvOutput = findViewById(R.id.tvOutput);

        btnDisplay.setOnClickListener(v -> {
            String n1 = etNum1.getText().toString().trim();
            String n2 = etNum2.getText().toString().trim();
            tvOutput.setText("First Number: " + n1 + "\nSecond Number: " + n2);
        });
    }
}
