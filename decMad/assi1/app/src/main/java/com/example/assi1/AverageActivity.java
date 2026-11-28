package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class AverageActivity extends AppCompatActivity {
    private Button btnCalculateAvg;

    private EditText etAvgNum1, etAvgNum2, etAvgNum3;

    private TextView tvAvgResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_average);

        etAvgNum1 = findViewById(R.id.etAvgNum1);
        etAvgNum2 = findViewById(R.id.etAvgNum2);
        etAvgNum3 = findViewById(R.id.etAvgNum3);
        btnCalculateAvg = findViewById(R.id.btnCalculateAvg);
        tvAvgResult = findViewById(R.id.tvAvgResult);


        btnCalculateAvg.setOnClickListener(v -> {
            String s1 = etAvgNum1.getText().toString().trim();
            String s2 = etAvgNum2.getText().toString().trim();
            String s3 = etAvgNum3.getText().toString().trim();

            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
                Toast.makeText(this, "Please enter all three numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                double n3 = Double.parseDouble(s3);

                double avg = (n1 + n2 + n3) / 3.0;
                tvAvgResult.setText(String.format(Locale.getDefault(), "Average = %.2f", avg));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number input", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

