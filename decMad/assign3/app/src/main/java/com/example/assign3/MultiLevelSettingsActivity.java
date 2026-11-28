package com.example.assign3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MultiLevelSettingsActivity extends AppCompatActivity {

    private View settingsRootLayout;
    private View cardSettingsContainer;
    private TextView tvSettingsTitle;
    private TextView tvSettingsDesc;
    private TextView tvSettingsPreview;
    private TextView tvActiveSettings;

    private String currentLanguage = "English";
    private String currentTheme = "Light";
    private String currentSize = "Medium";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multi_level_settings);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Multi-Level Settings");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        settingsRootLayout = findViewById(R.id.settingsRootLayout);
        cardSettingsContainer = findViewById(R.id.cardSettingsContainer);
        tvSettingsTitle = findViewById(R.id.tvSettingsTitle);
        tvSettingsDesc = findViewById(R.id.tvSettingsDesc);
        tvSettingsPreview = findViewById(R.id.tvSettingsPreview);
        tvActiveSettings = findViewById(R.id.tvActiveSettings);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract15, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.lang_english) {
            currentLanguage = "English";
            tvSettingsPreview.setText("Welcome to the Application Settings Interface!");
        } else if (id == R.id.lang_hindi) {
            currentLanguage = "Hindi (हिंदी)";
            tvSettingsPreview.setText("एप्लिकेशन सेटिंग्स इंटरफ़ेस में आपका स्वागत है!");
        } else if (id == R.id.lang_marathi) {
            currentLanguage = "Marathi (मराठी)";
            tvSettingsPreview.setText("ॲप्लिकेशन सेटिंग्ज इंटरफेसमध्ये आपले स्वागत आहे!");
        } else if (id == R.id.lang_spanish) {
            currentLanguage = "Spanish (Español)";
            tvSettingsPreview.setText("¡Bienvenido a la interfaz de configuración!");
        } else if (id == R.id.settings_theme_light) {
            currentTheme = "Light";
            settingsRootLayout.setBackgroundColor(Color.parseColor("#F4F6F9"));
            cardSettingsContainer.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvSettingsTitle.setTextColor(Color.parseColor("#1976D2"));
            tvSettingsPreview.setTextColor(Color.parseColor("#212121"));
        } else if (id == R.id.settings_theme_dark) {
            currentTheme = "Dark";
            settingsRootLayout.setBackgroundColor(Color.parseColor("#121212"));
            cardSettingsContainer.setBackgroundColor(Color.parseColor("#1E1E1E"));
            tvSettingsTitle.setTextColor(Color.parseColor("#90CAF9"));
            tvSettingsPreview.setTextColor(Color.parseColor("#E0E0E0"));
        } else if (id == R.id.settings_theme_teal) {
            currentTheme = "Teal";
            settingsRootLayout.setBackgroundColor(Color.parseColor("#E0F2F1"));
            cardSettingsContainer.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvSettingsTitle.setTextColor(Color.parseColor("#00897B"));
            tvSettingsPreview.setTextColor(Color.parseColor("#004D40"));
        } else if (id == R.id.settings_font_small) {
            currentSize = "Small";
            tvSettingsPreview.setTextSize(14f);
        } else if (id == R.id.settings_font_medium) {
            currentSize = "Medium";
            tvSettingsPreview.setTextSize(18f);
        } else if (id == R.id.settings_font_large) {
            currentSize = "Large";
            tvSettingsPreview.setTextSize(24f);
        } else {
            return super.onOptionsItemSelected(item);
        }

        updateStatus();
        Toast.makeText(this, "Setting Applied: " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return true;
    }

    private void updateStatus() {
        tvActiveSettings.setText("Language: " + currentLanguage + " | Theme: " + currentTheme + " | Font Size: " + currentSize);
    }
}
