package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class ToggleSnackbarStatesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Toggle Snackbar States");
        setContentView(R.layout.activity_toggle_snackbar_states);

        View root = findViewById(R.id.rootLayout);
        ToggleButton toggleButton = findViewById(R.id.toggleButton);

        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String message = isChecked ? "State is ON!" : "State is OFF!";
            Snackbar.make(root, message, Snackbar.LENGTH_SHORT).show();
        });
    }
}
