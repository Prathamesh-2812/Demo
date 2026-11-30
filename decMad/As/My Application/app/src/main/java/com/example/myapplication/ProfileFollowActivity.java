package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileFollowActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Profile App");
        setContentView(R.layout.activity_profile_follow);

        TextView tvStatus = findViewById(R.id.tvStatus);
        ToggleButton toggleFollow = findViewById(R.id.toggleFollow);

        toggleFollow.setOnCheckedChangeListener((buttonView, isChecked) -> {
            tvStatus.setText(isChecked ? "Following" : "Not Following");
        });
    }
}
