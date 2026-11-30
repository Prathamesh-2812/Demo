package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AverageOfThreeNumbersActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Average of Three Numbers");
        setContentView(R.layout.activity_average_of_three_numbers);

        EditText et1 = findViewById(R.id.et1);
        EditText et2 = findViewById(R.id.et2);
        EditText et3 = findViewById(R.id.et3);
        Button btnAvg = findViewById(R.id.btnAvg);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAvg.setOnClickListener(v -> {
            String s1 = et1.getText().toString().trim();
            String s2 = et2.getText().toString().trim();
            String s3 = et3.getText().toString().trim();
            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
                tvResult.setText("Enter all three numbers");
                return;
            }
            double avg = (Double.parseDouble(s1) + Double.parseDouble(s2) + Double.parseDouble(s3)) / 3.0;
            tvResult.setText("Average: " + avg);
        });
    }
}
