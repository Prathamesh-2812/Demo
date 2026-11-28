package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResetCounterActivity extends AppCompatActivity {
    private Button btnCountUp, btnResetCounter;

    private TextView tvResetCounter;

    private int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_counter);

        tvResetCounter = findViewById(R.id.tvResetCounter);
        btnCountUp = findViewById(R.id.btnCountUp);
        btnResetCounter = findViewById(R.id.btnResetCounter);


        btnCountUp.setOnClickListener(v -> {
            counter++;
            tvResetCounter.setText(String.valueOf(counter));
        });

        btnResetCounter.setOnClickListener(v -> {
            counter = 0;
            tvResetCounter.setText(String.valueOf(counter));
            Toast.makeText(this, "Counter reset to 0", Toast.LENGTH_SHORT).show();
        });

    }
}

