package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class ToggleBgColorActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Toggle Background Color");
        setContentView(R.layout.activity_toggle_bg_color);

        LinearLayout root = findViewById(R.id.rootLayout);
        ToggleButton toggleButton = findViewById(R.id.toggleButton);

        root.setBackgroundColor(Color.RED);
        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            root.setBackgroundColor(isChecked ? Color.GREEN : Color.RED);
        });
    }
}
