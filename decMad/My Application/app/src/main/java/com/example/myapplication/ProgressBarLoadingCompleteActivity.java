package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProgressBarLoadingCompleteActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("ProgressBar Loading Complete");
        setContentView(R.layout.activity_progress_bar_loading_complete);

        Button btnLoad = findViewById(R.id.btnLoad);
        ProgressBar progressBar = findViewById(R.id.progressBar);
        TextView tvStatus = findViewById(R.id.tvStatus);

        btnLoad.setOnClickListener(v -> {
            progressBar.setVisibility(View.VISIBLE);
            tvStatus.setText("Loading...");
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                progressBar.setVisibility(View.GONE);
                tvStatus.setText("Loading Complete!");
            }, 2500);
        });
    }
}
