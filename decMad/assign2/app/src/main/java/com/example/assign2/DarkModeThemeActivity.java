package com.example.assign2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class DarkModeThemeActivity extends AppCompatActivity {

    private View rootLayout;
    private TextView tvThemeTitle, tvThemeStatus;
    private ImageView ivThemeIcon;
    private ToggleButton tbThemeMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dark_mode_theme);

        rootLayout = findViewById(R.id.rootLayout);
        tvThemeTitle = findViewById(R.id.tvThemeTitle);
        tvThemeStatus = findViewById(R.id.tvThemeStatus);
        ivThemeIcon = findViewById(R.id.ivThemeIcon);
        tbThemeMode = findViewById(R.id.tbThemeMode);

        tbThemeMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // Switch to Dark Mode
                rootLayout.setBackgroundColor(Color.parseColor("#121212"));
                tvThemeTitle.setTextColor(Color.WHITE);
                tvThemeStatus.setTextColor(Color.parseColor("#BB86FC"));
                tvThemeStatus.setText("Current Theme: Dark Mode 🌙");

                Snackbar.make(rootLayout, "Dark Theme applied", Snackbar.LENGTH_SHORT).show();
            } else {
                // Switch to Light Mode
                rootLayout.setBackgroundColor(Color.WHITE);
                tvThemeTitle.setTextColor(Color.parseColor("#212121"));
                tvThemeStatus.setTextColor(Color.parseColor("#212121"));
                tvThemeStatus.setText("Current Theme: Light Mode ☀️");

                Snackbar.make(rootLayout, "Light Theme applied", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
