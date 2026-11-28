package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class StudentProfileActivity extends AppCompatActivity {

    private ToggleButton tbFollow;
    private TextView tvFollowStatus;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        rootLayout = findViewById(R.id.rootLayout);
        tbFollow = findViewById(R.id.tbFollow);
        tvFollowStatus = findViewById(R.id.tvFollowStatus);

        tbFollow.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                tvFollowStatus.setText("Status: Currently Following");
                Snackbar.make(rootLayout, "You are now following Rahul Sharma!", Snackbar.LENGTH_LONG)
                        .setAction("DISMISS", v -> {})
                        .show();
            } else {
                tvFollowStatus.setText("Status: Not Following");
                Snackbar.make(rootLayout, "You unfollowed Rahul Sharma.", Snackbar.LENGTH_SHORT)
                        .show();
            }
        });
    }
}
