package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class WifiToggleSnackbarActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("WiFi Toggle");
        setContentView(R.layout.activity_wifi_toggle_snackbar);

        View root = findViewById(R.id.rootLayout);
        ToggleButton toggleWifi = findViewById(R.id.toggleWifi);

        toggleWifi.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String msg = isChecked ? "WiFi Turned ON" : "WiFi Turned OFF";
            Snackbar.make(root, msg, Snackbar.LENGTH_SHORT).show();
        });
    }
}
