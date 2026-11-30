package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResetCounterActivity extends AppCompatActivity {
    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Reset Counter");
        setContentView(R.layout.activity_reset_counter);

        TextView tvCount = findViewById(R.id.tvCount);
        Button btnIncrement = findViewById(R.id.btnIncrement);
        Button btnReset = findViewById(R.id.btnReset);

        btnIncrement.setOnClickListener(v -> {
            count++;
            tvCount.setText("Count: " + count);
        });

        btnReset.setOnClickListener(v -> {
            count = 0;
            tvCount.setText("Count: 0");
        });
    }
}
