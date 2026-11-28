package com.example.assign3;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CompleteTextFormattingActivity extends AppCompatActivity {

    private TextView tvHierarchicalFormatted;
    private TextView tvHierarchicalStatus;

    private int activeColor = Color.BLACK;
    private String colorName = "Black";
    private int activeGravity = Gravity.START;
    private String alignName = "Left";
    private float activeSize = 20f;
    private int activeStyle = Typeface.NORMAL;
    private String styleName = "Normal";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complete_text_formatting);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Text Formatting System");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvHierarchicalFormatted = findViewById(R.id.tvHierarchicalFormatted);
        tvHierarchicalStatus = findViewById(R.id.tvHierarchicalStatus);
        applyFormatting();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract20, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.fmt_red) {
            activeColor = Color.parseColor("#E53935");
            colorName = "Red";
        } else if (id == R.id.fmt_green) {
            activeColor = Color.parseColor("#43A047");
            colorName = "Green";
        } else if (id == R.id.fmt_blue) {
            activeColor = Color.parseColor("#1E88E5");
            colorName = "Blue";
        } else if (id == R.id.fmt_purple) {
            activeColor = Color.parseColor("#8E24AA");
            colorName = "Purple";
        } else if (id == R.id.fmt_orange) {
            activeColor = Color.parseColor("#FB8C00");
            colorName = "Orange";
        } else if (id == R.id.fmt_black) {
            activeColor = Color.BLACK;
            colorName = "Black";
        } else if (id == R.id.fmt_align_left) {
            activeGravity = Gravity.START;
            alignName = "Left";
        } else if (id == R.id.fmt_align_center) {
            activeGravity = Gravity.CENTER;
            alignName = "Center";
        } else if (id == R.id.fmt_align_right) {
            activeGravity = Gravity.END;
            alignName = "Right";
        } else if (id == R.id.fmt_size_14) {
            activeSize = 14f;
        } else if (id == R.id.fmt_size_18) {
            activeSize = 18f;
        } else if (id == R.id.fmt_size_24) {
            activeSize = 24f;
        } else if (id == R.id.fmt_size_32) {
            activeSize = 32f;
        } else if (id == R.id.fmt_size_40) {
            activeSize = 40f;
        } else if (id == R.id.fmt_style_bold) {
            activeStyle = Typeface.BOLD;
            styleName = "Bold";
        } else if (id == R.id.fmt_style_italic) {
            activeStyle = Typeface.ITALIC;
            styleName = "Italic";
        } else if (id == R.id.fmt_style_bold_italic) {
            activeStyle = Typeface.BOLD_ITALIC;
            styleName = "Bold Italic";
        } else if (id == R.id.fmt_style_normal) {
            activeStyle = Typeface.NORMAL;
            styleName = "Normal";
        } else {
            return super.onOptionsItemSelected(item);
        }

        applyFormatting();
        Toast.makeText(this, "Applied: " + item.getTitle(), Toast.LENGTH_SHORT).show();
        return true;
    }

    private void applyFormatting() {
        tvHierarchicalFormatted.setTextColor(activeColor);
        tvHierarchicalFormatted.setGravity(activeGravity);
        tvHierarchicalFormatted.setTextSize(activeSize);
        tvHierarchicalFormatted.setTypeface(null, activeStyle);
        tvHierarchicalStatus.setText("Color: " + colorName + " | Align: " + alignName + " | Size: " + (int) activeSize + "sp | Style: " + styleName);
    }
}
