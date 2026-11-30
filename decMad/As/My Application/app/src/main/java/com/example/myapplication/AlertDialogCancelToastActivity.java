package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AlertDialogCancelToastActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("AlertDialog Cancel Toast");
        setContentView(R.layout.activity_alert_dialog_cancel_toast);

        Button btnAction = findViewById(R.id.btnAction);
        btnAction.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Action")
                    .setMessage("Click Cancel to see Toast.")
                    .setPositiveButton("OK", null)
                    .setNegativeButton("Cancel", (d, w) ->
                            Toast.makeText(this, "You clicked Cancel!", Toast.LENGTH_SHORT).show())
                    .show();
        });
    }
}
