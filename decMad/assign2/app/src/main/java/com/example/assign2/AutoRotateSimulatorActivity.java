package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class AutoRotateSimulatorActivity extends AppCompatActivity {

    private ImageView ivRotateIcon;
    private TextView tvRotateStatus;
    private ToggleButton tbAutoRotate;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auto_rotate_simulator);

        rootLayout = findViewById(R.id.rootLayout);
        ivRotateIcon = findViewById(R.id.ivRotateIcon);
        tvRotateStatus = findViewById(R.id.tvRotateStatus);
        tbAutoRotate = findViewById(R.id.tbAutoRotate);

        tbAutoRotate.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivRotateIcon.setRotation(90f);
                tvRotateStatus.setText("Auto-Rotate: ON 🔄 (Screen will rotate)");
                tvRotateStatus.setTextColor(0xFF1B5E20);
                Snackbar.make(rootLayout, "Auto-Rotate is now ENABLED", Snackbar.LENGTH_SHORT).show();
            } else {
                ivRotateIcon.setRotation(0f);
                tvRotateStatus.setText("Auto-Rotate: OFF (Portrait Locked)");
                tvRotateStatus.setTextColor(0xFF2E7D32);
                Snackbar.make(rootLayout, "Auto-Rotate is LOCKED in Portrait", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
