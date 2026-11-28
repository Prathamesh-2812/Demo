package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class ProfileDashboardActivity extends AppCompatActivity {

    private TextView tvDashFollowers, tvDashStatus;
    private ToggleButton tbDashFollow;
    private Button btnUpdateStatus;
    private View rootLayout;

    private int followersCount = 1420;
    private boolean isBusy = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_dashboard);

        rootLayout = findViewById(R.id.rootLayout);
        tvDashFollowers = findViewById(R.id.tvDashFollowers);
        tvDashStatus = findViewById(R.id.tvDashStatus);
        tbDashFollow = findViewById(R.id.tbDashFollow);
        btnUpdateStatus = findViewById(R.id.btnUpdateStatus);

        tbDashFollow.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                followersCount++;
                tvDashFollowers.setText("Followers: " + followersCount + " • Following: 380");
                Snackbar.make(rootLayout, "You are now following @johndoe_official!", Snackbar.LENGTH_LONG)
                        .setAction("UNDO", v -> tbDashFollow.setChecked(false))
                        .show();
            } else {
                followersCount--;
                tvDashFollowers.setText("Followers: " + followersCount + " • Following: 380");
                Snackbar.make(rootLayout, "You unfollowed @johndoe_official.", Snackbar.LENGTH_SHORT)
                        .show();
            }
        });

        btnUpdateStatus.setOnClickListener(v -> {
            isBusy = !isBusy;
            if (isBusy) {
                tvDashStatus.setText("Status: In a Zone • Busy Coding 💻");
                tvDashStatus.setTextColor(0xFFD32F2F);
                btnUpdateStatus.setText("Change Status to 'Available'");
                Snackbar.make(rootLayout, "Profile status updated to Busy!", Snackbar.LENGTH_SHORT).show();
            } else {
                tvDashStatus.setText("Status: Available for Collaboration 🚀");
                tvDashStatus.setTextColor(0xFF2E7D32);
                btnUpdateStatus.setText("Change Status to 'Busy with Code'");
                Snackbar.make(rootLayout, "Profile status updated to Available!", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
