package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class HotspotSimulatorActivity extends AppCompatActivity {

    private ImageView ivHotspot;
    private TextView tvHotspotStatus;
    private ToggleButton tbHotspot;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotspot_simulator);

        rootLayout = findViewById(R.id.rootLayout);
        ivHotspot = findViewById(R.id.ivHotspot);
        tvHotspotStatus = findViewById(R.id.tvHotspotStatus);
        tbHotspot = findViewById(R.id.tbHotspot);

        tbHotspot.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivHotspot.setAlpha(1.0f);
                tvHotspotStatus.setText("Hotspot: ON 📶 (Network: 'AndroidAP')");
                tvHotspotStatus.setTextColor(0xFF00796B);

                Snackbar.make(rootLayout, "Hotspot active. Data consumption may increase!", Snackbar.LENGTH_LONG)
                        .setAction("TURN OFF", v -> tbHotspot.setChecked(false))
                        .show();
            } else {
                ivHotspot.setAlpha(0.35f);
                tvHotspotStatus.setText("Hotspot: OFF (No devices connected)");
                tvHotspotStatus.setTextColor(0xFF004D40);

                Snackbar.make(rootLayout, "Mobile Hotspot disabled", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
