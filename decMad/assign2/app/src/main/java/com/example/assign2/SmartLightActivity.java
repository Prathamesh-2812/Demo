package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class SmartLightActivity extends AppCompatActivity {

    private ImageView ivBulb1, ivBulb2, ivBulb3;
    private TextView tvBulb1Status, tvBulb2Status, tvBulb3Status;
    private ToggleButton tbBulb1, tbBulb2, tbBulb3;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_light);

        rootLayout = findViewById(R.id.rootLayout);

        ivBulb1 = findViewById(R.id.ivBulb1);
        ivBulb2 = findViewById(R.id.ivBulb2);
        ivBulb3 = findViewById(R.id.ivBulb3);

        tvBulb1Status = findViewById(R.id.tvBulb1Status);
        tvBulb2Status = findViewById(R.id.tvBulb2Status);
        tvBulb3Status = findViewById(R.id.tvBulb3Status);

        tbBulb1 = findViewById(R.id.tbBulb1);
        tbBulb2 = findViewById(R.id.tbBulb2);
        tbBulb3 = findViewById(R.id.tbBulb3);

        setupBulbControl(tbBulb1, ivBulb1, tvBulb1Status, "Living Room Light");
        setupBulbControl(tbBulb2, ivBulb2, tvBulb2Status, "Bedroom Light");
        setupBulbControl(tbBulb3, ivBulb3, tvBulb3Status, "Kitchen Light");
    }

    private void setupBulbControl(ToggleButton toggleButton, ImageView imageView, TextView statusTextView, String roomName) {
        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imageView.setImageResource(R.drawable.ic_bulb_on);
                statusTextView.setText("Status: ON");
                statusTextView.setTextColor(0xFFF57F17);
                Snackbar.make(rootLayout, roomName + " turned ON 💡", Snackbar.LENGTH_SHORT).show();
            } else {
                imageView.setImageResource(R.drawable.ic_bulb_off);
                statusTextView.setText("Status: OFF");
                statusTextView.setTextColor(0xFF757575);
                Snackbar.make(rootLayout, roomName + " turned OFF", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
