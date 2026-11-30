package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AlertDialogOkToastActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("AlertDialog OK Toast");
        setContentView(R.layout.activity_alert_dialog_ok_toast);

        Button btnAction = findViewById(R.id.btnAction);
        btnAction.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Confirm")
                    .setMessage("Click OK to see Toast.")
                    .setPositiveButton("OK", (d, w) ->
                            Toast.makeText(this, "You clicked OK!", Toast.LENGTH_SHORT).show())
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}
