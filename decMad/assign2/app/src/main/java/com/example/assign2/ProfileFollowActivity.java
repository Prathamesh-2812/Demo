package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class ProfileFollowActivity extends AppCompatActivity {

    private ToggleButton tbUser1, tbUser2, tbUser3;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_follow);

        rootLayout = findViewById(R.id.rootLayout);
        tbUser1 = findViewById(R.id.tbUser1);
        tbUser2 = findViewById(R.id.tbUser2);
        tbUser3 = findViewById(R.id.tbUser3);

        setupFollowToggle(tbUser1, "Amit Patel (@amit_dev)");
        setupFollowToggle(tbUser2, "Sneha Reddy (@sneha_ui)");
        setupFollowToggle(tbUser3, "Priya Sharma (@priya_ai)");
    }

    private void setupFollowToggle(ToggleButton toggleButton, String userName) {
        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Snackbar.make(rootLayout, "You started following " + userName + "! 👤", Snackbar.LENGTH_SHORT)
                        .show();
            } else {
                Snackbar.make(rootLayout, "You unfollowed " + userName + ".", Snackbar.LENGTH_SHORT)
                        .show();
            }
        });
    }
}
