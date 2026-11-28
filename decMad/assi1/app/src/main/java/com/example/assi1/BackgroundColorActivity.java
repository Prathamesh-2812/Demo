package com.example.assi1;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BackgroundColorActivity extends AppCompatActivity {

    private LinearLayout layoutColorRoot;
    private RadioGroup rgColors;
    private TextView tvColorStatus;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_background_color);

        layoutColorRoot = findViewById(R.id.layoutColorRoot);
        rgColors = findViewById(R.id.rgColors);
        tvColorStatus = findViewById(R.id.tvColorStatus);


        rgColors.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbRed) {
                layoutColorRoot.setBackgroundColor(Color.parseColor("#FFCDD2"));
                tvColorStatus.setText("Selected Color: RED");
            } else if (checkedId == R.id.rbGreen) {
                layoutColorRoot.setBackgroundColor(Color.parseColor("#C8E6C9"));
                tvColorStatus.setText("Selected Color: GREEN");
            } else if (checkedId == R.id.rbBlue) {
                layoutColorRoot.setBackgroundColor(Color.parseColor("#BBDEFB"));
                tvColorStatus.setText("Selected Color: BLUE");
            }
        });

    }
}

