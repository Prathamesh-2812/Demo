package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class AirplaneModeActivity extends AppCompatActivity {

    private ImageView ivAirplane;
    private TextView tvAirplaneStatus;
    private ToggleButton tbAirplane;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_airplane_mode);

        rootLayout = findViewById(R.id.rootLayout);
        ivAirplane = findViewById(R.id.ivAirplane);
        tvAirplaneStatus = findViewById(R.id.tvAirplaneStatus);
        tbAirplane = findViewById(R.id.tbAirplane);

        tbAirplane.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivAirplane.setAlpha(1.0f);
                tvAirplaneStatus.setText("Airplane Mode: ON ✈️ (All radios off)");
                tvAirplaneStatus.setTextColor(0xFF0277BD);

                Snackbar.make(rootLayout, "Airplane Mode is turned ON", Snackbar.LENGTH_LONG)
                        .setAction("TURN OFF", v -> tbAirplane.setChecked(false))
                        .show();
            } else {
                ivAirplane.setAlpha(0.35f);
                tvAirplaneStatus.setText("Airplane Mode: OFF");
                tvAirplaneStatus.setTextColor(0xFF546E7A);

                Snackbar.make(rootLayout, "Airplane Mode turned OFF", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
