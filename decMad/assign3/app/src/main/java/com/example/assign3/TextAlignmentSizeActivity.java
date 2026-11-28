package com.example.assign3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TextAlignmentSizeActivity extends AppCompatActivity {

    private TextView tvAlignedSizeText;
    private TextView tvAlignStatus;

    private int currentColor = Color.parseColor("#212121");
    private String colorName = "Dark";
    private int currentGravity = Gravity.CENTER;
    private String alignName = "Center";
    private float currentSize = 22f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_alignment_size);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Text Alignment & Size");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvAlignedSizeText = findViewById(R.id.tvAlignedSizeText);
        tvAlignStatus = findViewById(R.id.tvAlignStatus);
        updatePreview();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract8, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.color_red) {
            currentColor = Color.parseColor("#E53935");
            colorName = "Red";
        } else if (id == R.id.color_green) {
            currentColor = Color.parseColor("#43A047");
            colorName = "Green";
        } else if (id == R.id.color_blue) {
            currentColor = Color.parseColor("#1E88E5");
            colorName = "Blue";
        } else if (id == R.id.color_dark_gray) {
            currentColor = Color.parseColor("#37474F");
            colorName = "Dark Gray";
        } else if (id == R.id.align_left) {
            currentGravity = Gravity.START;
            alignName = "Left";
        } else if (id == R.id.align_center) {
            currentGravity = Gravity.CENTER;
            alignName = "Center";
        } else if (id == R.id.align_right) {
            currentGravity = Gravity.END;
            alignName = "Right";
        } else if (id == R.id.size_16) {
            currentSize = 16f;
        } else if (id == R.id.size_22) {
            currentSize = 22f;
        } else if (id == R.id.size_28) {
            currentSize = 28f;
        } else if (id == R.id.size_36) {
            currentSize = 36f;
        } else {
            return super.onOptionsItemSelected(item);
        }

        updatePreview();
        Toast.makeText(this, "Selected: " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return true;
    }

    private void updatePreview() {
        tvAlignedSizeText.setTextColor(currentColor);
        tvAlignedSizeText.setGravity(currentGravity);
        tvAlignedSizeText.setTextSize(currentSize);
        tvAlignStatus.setText("Current: Color=" + colorName + " | Align=" + alignName + " | Size=" + (int) currentSize + "sp");
    }
}
