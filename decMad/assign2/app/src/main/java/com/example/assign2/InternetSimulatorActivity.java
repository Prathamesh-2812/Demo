package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class InternetSimulatorActivity extends AppCompatActivity {

    private ImageView ivInternetIcon;
    private TextView tvConnectionStatus, tvConnectionDetails;
    private ToggleButton tbInternet;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internet_simulator);

        rootLayout = findViewById(R.id.rootLayout);
        ivInternetIcon = findViewById(R.id.ivInternetIcon);
        tvConnectionStatus = findViewById(R.id.tvConnectionStatus);
        tvConnectionDetails = findViewById(R.id.tvConnectionDetails);
        tbInternet = findViewById(R.id.tbInternet);

        tbInternet.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ivInternetIcon.setImageResource(R.drawable.ic_internet_on);
                tvConnectionStatus.setText("Connected to Internet");
                tvConnectionStatus.setTextColor(0xFF2E7D32);
                tvConnectionDetails.setText("Speed: 100 Mbps • Latency: 12ms • Status: Online");

                Snackbar.make(rootLayout, "Internet connected successfully! 🌐", Snackbar.LENGTH_SHORT)
                        .show();
            } else {
                ivInternetIcon.setImageResource(R.drawable.ic_internet_off);
                tvConnectionStatus.setText("No Internet Connection");
                tvConnectionStatus.setTextColor(0xFFC62828);
                tvConnectionDetails.setText("Disconnected • Please check your network settings");

                Snackbar.make(rootLayout, "You are offline. No network access.", Snackbar.LENGTH_LONG)
                        .setAction("RETRY", v -> tbInternet.setChecked(true))
                        .show();
            }
        });
    }
}
