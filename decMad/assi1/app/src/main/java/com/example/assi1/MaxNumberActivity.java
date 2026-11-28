package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MaxNumberActivity extends AppCompatActivity {
    private Button btnFindMax;

    private EditText etMaxNum1, etMaxNum2;

    private TextView tvMaxResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_max_number);

        etMaxNum1 = findViewById(R.id.etMaxNum1);
        etMaxNum2 = findViewById(R.id.etMaxNum2);
        btnFindMax = findViewById(R.id.btnFindMax);
        tvMaxResult = findViewById(R.id.tvMaxResult);


        btnFindMax.setOnClickListener(v -> {
            String s1 = etMaxNum1.getText().toString().trim();
            String s2 = etMaxNum2.getText().toString().trim();

            if (s1.isEmpty() || s2.isEmpty()) {
                Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);

                if (n1 > n2) {
                    tvMaxResult.setText("Maximum Number is: " + n1);
                } else if (n2 > n1) {
                    tvMaxResult.setText("Maximum Number is: " + n2);
                } else {
                    tvMaxResult.setText("Both numbers are Equal (" + n1 + ")");
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number input", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

