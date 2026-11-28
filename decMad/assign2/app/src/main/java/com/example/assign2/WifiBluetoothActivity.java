package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class WifiBluetoothActivity extends AppCompatActivity {

    private ImageView ivWifiState, ivBluetoothState;
    private TextView tvWifiStatus, tvBluetoothStatus;
    private ToggleButton tbWifi, tbBluetooth;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wifi_bluetooth);

        rootLayout = findViewById(R.id.rootLayout);
        ivWifiState = findViewById(R.id.ivWifiState);
        ivBluetoothState = findViewById(R.id.ivBluetoothState);
        tvWifiStatus = findViewById(R.id.tvWifiStatus);
        tvBluetoothStatus = findViewById(R.id.tvBluetoothStatus);
        tbWifi = findViewById(R.id.tbWifi);
        tbBluetooth = findViewById(R.id.tbBluetooth);

        tbWifi.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivWifiState.setImageResource(R.drawable.ic_wifi_on);
                tvWifiStatus.setText("Status: Connected to Home_5G");
                tvWifiStatus.setTextColor(0xFF1E88E5);
                Snackbar.make(rootLayout, "WiFi is turned ON 📶", Snackbar.LENGTH_SHORT).show();
            } else {
                ivWifiState.setImageResource(R.drawable.ic_wifi_off);
                tvWifiStatus.setText("Status: OFF");
                tvWifiStatus.setTextColor(0xFF757575);
                Snackbar.make(rootLayout, "WiFi turned OFF", Snackbar.LENGTH_SHORT).show();
            }
        });

        tbBluetooth.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivBluetoothState.setImageResource(R.drawable.ic_bluetooth_on);
                tvBluetoothStatus.setText("Status: Visible to nearby devices");
                tvBluetoothStatus.setTextColor(0xFF1565C0);
                Snackbar.make(rootLayout, "Bluetooth is turned ON ᛒ", Snackbar.LENGTH_SHORT).show();
            } else {
                ivBluetoothState.setImageResource(R.drawable.ic_bluetooth_off);
                tvBluetoothStatus.setText("Status: OFF");
                tvBluetoothStatus.setTextColor(0xFF757575);
                Snackbar.make(rootLayout, "Bluetooth turned OFF", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
