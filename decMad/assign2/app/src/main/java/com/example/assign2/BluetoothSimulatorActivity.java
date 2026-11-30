package com.example.assign2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class BluetoothSimulatorActivity extends AppCompatActivity {

    private ImageView ivBluetooth;
    private TextView tvBluetoothStatus;
    private ToggleButton tbBluetooth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bluetooth_simulator);

        ivBluetooth = findViewById(R.id.ivBluetooth);
        tvBluetoothStatus = findViewById(R.id.tvBluetoothStatus);
        tbBluetooth = findViewById(R.id.tbBluetooth);

        tbBluetooth.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivBluetooth.setImageResource(R.drawable.ic_bluetooth_on);
                tvBluetoothStatus.setText("Bluetooth: CONNECTED 📶");
                tvBluetoothStatus.setTextColor(0xFF00838F);
                Toast.makeText(this, "Bluetooth Connected to 'Echo_Speaker' 🎧", Toast.LENGTH_SHORT).show();
            } else {
                ivBluetooth.setImageResource(R.drawable.ic_bluetooth_off);
                tvBluetoothStatus.setText("Bluetooth: DISCONNECTED");
                tvBluetoothStatus.setTextColor(0xFF546E7A);
                Toast.makeText(this, "Bluetooth Disconnected", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
