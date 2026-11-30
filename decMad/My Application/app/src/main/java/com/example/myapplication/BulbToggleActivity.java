package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class BulbToggleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Bulb ON/OFF");
        setContentView(R.layout.activity_bulb_toggle);

        ImageView ivBulb = findViewById(R.id.ivBulb);
        ToggleButton toggleBulb = findViewById(R.id.toggleBulb);

        toggleBulb.setOnCheckedChangeListener((buttonView, isChecked) -> {
            ivBulb.setImageResource(isChecked ? R.drawable.ic_bulb_on : R.drawable.ic_bulb_off);
        });
    }
}
