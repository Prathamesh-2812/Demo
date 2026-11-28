package com.example.assign3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DynamicThemeSelectionActivity extends AppCompatActivity {

    private View themeRootLayout;
    private View cardContainer;
    private TextView tvThemeTitle;
    private TextView tvThemeDesc;
    private TextView tvCurrentThemeStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dynamic_theme_selection);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Dynamic Theme Selection");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        themeRootLayout = findViewById(R.id.themeRootLayout);
        cardContainer = findViewById(R.id.cardContainer);
        tvThemeTitle = findViewById(R.id.tvThemeTitle);
        tvThemeDesc = findViewById(R.id.tvThemeDesc);
        tvCurrentThemeStatus = findViewById(R.id.tvCurrentThemeStatus);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract6, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.theme_light) {
            themeRootLayout.setBackgroundColor(Color.parseColor("#F4F6F9"));
            cardContainer.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvThemeTitle.setTextColor(Color.parseColor("#1976D2"));
            tvThemeDesc.setTextColor(Color.parseColor("#757575"));
            tvCurrentThemeStatus.setText("Theme: Light Theme Applied");
            Toast.makeText(this, "Light Theme Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.theme_dark) {
            themeRootLayout.setBackgroundColor(Color.parseColor("#121212"));
            cardContainer.setBackgroundColor(Color.parseColor("#1E1E1E"));
            tvThemeTitle.setTextColor(Color.parseColor("#90CAF9"));
            tvThemeDesc.setTextColor(Color.parseColor("#B0BEC5"));
            tvCurrentThemeStatus.setText("Theme: Dark Theme Applied");
            Toast.makeText(this, "Dark Theme Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.theme_sunset) {
            themeRootLayout.setBackgroundColor(Color.parseColor("#FFF3E0"));
            cardContainer.setBackgroundColor(Color.parseColor("#FFE0B2"));
            tvThemeTitle.setTextColor(Color.parseColor("#E65100"));
            tvThemeDesc.setTextColor(Color.parseColor("#BF360C"));
            tvCurrentThemeStatus.setText("Theme: Warm Sunset Theme Applied");
            Toast.makeText(this, "Sunset Theme Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.bg_teal) {
            themeRootLayout.setBackgroundColor(Color.parseColor("#E0F2F1"));
            tvCurrentThemeStatus.setText("Color: Teal Accent Selected");
            Toast.makeText(this, "Teal Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.bg_orange) {
            themeRootLayout.setBackgroundColor(Color.parseColor("#FFE0B2"));
            tvCurrentThemeStatus.setText("Color: Orange Accent Selected");
            Toast.makeText(this, "Orange Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.bg_purple) {
            themeRootLayout.setBackgroundColor(Color.parseColor("#F3E5F5"));
            tvCurrentThemeStatus.setText("Color: Purple Accent Selected");
            Toast.makeText(this, "Purple Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.bg_green) {
            themeRootLayout.setBackgroundColor(Color.parseColor("#E8F5E9"));
            tvCurrentThemeStatus.setText("Color: Green Accent Selected");
            Toast.makeText(this, "Green Selected", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
