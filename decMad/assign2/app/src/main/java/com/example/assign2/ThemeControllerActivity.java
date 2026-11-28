package com.example.assign2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class ThemeControllerActivity extends AppCompatActivity {

    private View themeRootLayout, cardLayout;
    private TextView tvThemeHeader, tvThemeTitle, tvThemeDescription;
    private ImageView ivThemeIcon;
    private ToggleButton tbTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_theme_controller);

        themeRootLayout = findViewById(R.id.themeRootLayout);
        cardLayout = findViewById(R.id.cardLayout);
        tvThemeHeader = findViewById(R.id.tvThemeHeader);
        tvThemeTitle = findViewById(R.id.tvThemeTitle);
        tvThemeDescription = findViewById(R.id.tvThemeDescription);
        ivThemeIcon = findViewById(R.id.ivThemeIcon);
        tbTheme = findViewById(R.id.tbTheme);

        tbTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // Switch to Dark Theme
                themeRootLayout.setBackgroundColor(Color.parseColor("#121212"));
                cardLayout.setBackgroundColor(Color.parseColor("#1E1E1E"));
                tvThemeHeader.setTextColor(Color.parseColor("#90CAF9"));
                tvThemeTitle.setText("Dark Theme Active");
                tvThemeTitle.setTextColor(Color.parseColor("#FFFFFF"));
                tvThemeDescription.setTextColor(Color.parseColor("#B0BEC5"));
                ivThemeIcon.setImageResource(R.drawable.ic_bulb_off);
                Toast.makeText(this, "Switched to Dark Theme 🌙", Toast.LENGTH_SHORT).show();
            } else {
                // Switch to Light Theme
                themeRootLayout.setBackgroundColor(Color.parseColor("#F4F6F9"));
                cardLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
                tvThemeHeader.setTextColor(Color.parseColor("#1976D2"));
                tvThemeTitle.setText("Light Theme Active");
                tvThemeTitle.setTextColor(Color.parseColor("#212121"));
                tvThemeDescription.setTextColor(Color.parseColor("#616161"));
                ivThemeIcon.setImageResource(R.drawable.ic_bulb_on);
                Toast.makeText(this, "Switched to Light Theme ☀️", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
