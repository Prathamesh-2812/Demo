package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoadingProgressBarActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Loading Screen");
        setContentView(R.layout.activity_loading_progress_bar);

        ProgressBar progressBar = findViewById(R.id.progressBar);
        TextView tvStatus = findViewById(R.id.tvStatus);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            progressBar.setVisibility(View.GONE);
            tvStatus.setText("Welcome! Screen Loaded.");
        }, 2500);
    }
}
