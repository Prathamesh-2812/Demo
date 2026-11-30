package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CustomProfileDialogActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Profile AlertDialog");
        setContentView(R.layout.activity_custom_profile_dialog);

        Button btnAction = findViewById(R.id.btnAction);
        btnAction.setOnClickListener(v -> {
            View dialogView = getLayoutInflater().inflate(R.layout.dialog_profile_welcome, null);
            new AlertDialog.Builder(this)
                    .setView(dialogView)
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}
