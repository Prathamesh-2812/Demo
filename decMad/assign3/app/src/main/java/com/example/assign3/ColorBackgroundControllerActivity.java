package com.example.assign3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class ColorBackgroundControllerActivity extends AppCompatActivity {

    private View colorBgRootLayout;
    private View cardColorBg;
    private TextView tvDynamicColored;
    private TextView tvColorStatus;
    private Button btnChangeTextColor;
    private Button btnChangeBgColor;

    private String textClrName = "Default";
    private String bgClrName = "Default";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_color_background_controller);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Color & Background Controller");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        colorBgRootLayout = findViewById(R.id.colorBgRootLayout);
        cardColorBg = findViewById(R.id.cardColorBg);
        tvDynamicColored = findViewById(R.id.tvDynamicColored);
        tvColorStatus = findViewById(R.id.tvColorStatus);
        btnChangeTextColor = findViewById(R.id.btnChangeTextColor);
        btnChangeBgColor = findViewById(R.id.btnChangeBgColor);

        btnChangeTextColor.setOnClickListener(v -> showTextColorPopup());
        btnChangeBgColor.setOnClickListener(v -> showBgColorPopup());
    }

    private void showTextColorPopup() {
        PopupMenu popup = new PopupMenu(this, btnChangeTextColor);
        popup.getMenuInflater().inflate(R.menu.menu_pract12, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_color_red) {
                tvDynamicColored.setTextColor(Color.parseColor("#E53935"));
                textClrName = "Red";
            } else if (id == R.id.pop_color_green) {
                tvDynamicColored.setTextColor(Color.parseColor("#43A047"));
                textClrName = "Green";
            } else if (id == R.id.pop_color_blue) {
                tvDynamicColored.setTextColor(Color.parseColor("#1E88E5"));
                textClrName = "Blue";
            } else if (id == R.id.pop_color_yellow) {
                tvDynamicColored.setTextColor(Color.parseColor("#FBC02D"));
                textClrName = "Yellow";
            }
            updateStatus();
            Toast.makeText(this, "Text Color: " + textClrName, Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }

    private void showBgColorPopup() {
        PopupMenu popup = new PopupMenu(this, btnChangeBgColor);
        popup.getMenuInflater().inflate(R.menu.menu_pract12, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_color_red) {
                colorBgRootLayout.setBackgroundColor(Color.parseColor("#FFCDD2"));
                bgClrName = "Light Red";
            } else if (id == R.id.pop_color_green) {
                colorBgRootLayout.setBackgroundColor(Color.parseColor("#C8E6C9"));
                bgClrName = "Light Green";
            } else if (id == R.id.pop_color_blue) {
                colorBgRootLayout.setBackgroundColor(Color.parseColor("#BBDEFB"));
                bgClrName = "Light Blue";
            } else if (id == R.id.pop_color_yellow) {
                colorBgRootLayout.setBackgroundColor(Color.parseColor("#FFF9C4"));
                bgClrName = "Light Yellow";
            }
            updateStatus();
            Toast.makeText(this, "Background: " + bgClrName, Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }

    private void updateStatus() {
        tvColorStatus.setText("Text Color: " + textClrName + " | Background: " + bgClrName);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
