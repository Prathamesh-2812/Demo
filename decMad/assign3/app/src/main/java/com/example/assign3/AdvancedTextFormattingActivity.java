package com.example.assign3;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdvancedTextFormattingActivity extends AppCompatActivity {

    private TextView tvFormattedText;
    private TextView tvFormatStatus;

    private float currentSize = 20f;
    private int currentColor = Color.BLACK;
    private int currentStyle = Typeface.NORMAL;
    private String colorName = "Black";
    private String styleName = "Normal";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_advanced_text_formatting);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Advanced Text Formatting");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvFormattedText = findViewById(R.id.tvFormattedText);
        tvFormatStatus = findViewById(R.id.tvFormatStatus);
        updatePreview();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract2, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.size_small) {
            currentSize = 16f;
        } else if (id == R.id.size_medium) {
            currentSize = 22f;
        } else if (id == R.id.size_large) {
            currentSize = 30f;
        } else if (id == R.id.color_red) {
            currentColor = Color.parseColor("#E53935");
            colorName = "Red";
        } else if (id == R.id.color_green) {
            currentColor = Color.parseColor("#43A047");
            colorName = "Green";
        } else if (id == R.id.color_blue) {
            currentColor = Color.parseColor("#1E88E5");
            colorName = "Blue";
        } else if (id == R.id.style_bold) {
            currentStyle = Typeface.BOLD;
            styleName = "Bold";
        } else if (id == R.id.style_italic) {
            currentStyle = Typeface.ITALIC;
            styleName = "Italic";
        } else if (id == R.id.style_normal) {
            currentStyle = Typeface.NORMAL;
            styleName = "Normal";
        } else {
            return super.onOptionsItemSelected(item);
        }

        updatePreview();
        Toast.makeText(this, "Applied: " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return true;
    }

    private void updatePreview() {
        tvFormattedText.setTextSize(currentSize);
        tvFormattedText.setTextColor(currentColor);
        tvFormattedText.setTypeface(null, currentStyle);
        tvFormatStatus.setText("Current: Size=" + (int) currentSize + "sp | Color=" + colorName + " | Style=" + styleName);
    }
}
