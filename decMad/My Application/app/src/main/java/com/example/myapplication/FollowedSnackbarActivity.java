package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class FollowedSnackbarActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Followed Snackbar");
        setContentView(R.layout.activity_followed_snackbar);

        View root = findViewById(R.id.rootLayout);
        ToggleButton toggleFollow = findViewById(R.id.toggleFollow);

        toggleFollow.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String msg = isChecked ? "Followed" : "Unfollowed";
            Snackbar.make(root, msg, Snackbar.LENGTH_SHORT).show();
        });
    }
}
