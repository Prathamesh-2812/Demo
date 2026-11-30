package com.example.assign2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class FlashlightActivity extends AppCompatActivity {

    private ImageView ivFlashlight;
    private TextView tvFlashlightStatus;
    private ToggleButton tbFlashlight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashlight);

        ivFlashlight = findViewById(R.id.ivFlashlight);
        tvFlashlightStatus = findViewById(R.id.tvFlashlightStatus);
        tbFlashlight = findViewById(R.id.tbFlashlight);

        tbFlashlight.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivFlashlight.setImageResource(R.drawable.ic_flashlight_on);
                tvFlashlightStatus.setText("Flashlight: ON 🔦");
                tvFlashlightStatus.setTextColor(0xFFF57F17);
                Toast.makeText(FlashlightActivity.this, "Flashlight Turned ON 💡", Toast.LENGTH_SHORT).show();
            } else {
                ivFlashlight.setImageResource(R.drawable.ic_flashlight_off);
                tvFlashlightStatus.setText("Flashlight: OFF");
                tvFlashlightStatus.setTextColor(0xFF757575);
                Toast.makeText(FlashlightActivity.this, "Flashlight Turned OFF", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
