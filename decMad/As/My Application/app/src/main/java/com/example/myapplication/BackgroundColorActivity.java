package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class BackgroundColorActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Background Color");
        setContentView(R.layout.activity_background_color);

        LinearLayout rootLayout = findViewById(R.id.rootLayout);
        RadioGroup rgColors = findViewById(R.id.rgColors);

        rgColors.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbRed) {
                rootLayout.setBackgroundColor(Color.RED);
            } else if (checkedId == R.id.rbGreen) {
                rootLayout.setBackgroundColor(Color.GREEN);
            } else if (checkedId == R.id.rbBlue) {
                rootLayout.setBackgroundColor(Color.BLUE);
            }
        });
    }
}
