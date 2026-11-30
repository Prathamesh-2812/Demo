package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class ToggleTextColorActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Toggle TextView Color");
        setContentView(R.layout.activity_toggle_text_color);

        TextView tvSample = findViewById(R.id.tvSample);
        ToggleButton toggleColor = findViewById(R.id.toggleColor);

        toggleColor.setOnCheckedChangeListener((buttonView, isChecked) -> {
            tvSample.setTextColor(isChecked ? Color.BLUE : Color.BLACK);
        });
    }
}
