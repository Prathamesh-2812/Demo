package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AlertDialogActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("AlertDialog OK/Cancel");
        setContentView(R.layout.activity_alert_dialog);

        Button btnAction = findViewById(R.id.btnAction);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAction.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Alert")
                    .setMessage("Do you want to proceed?")
                    .setPositiveButton("OK", (d, w) -> tvResult.setText("Clicked OK"))
                    .setNegativeButton("Cancel", (d, w) -> tvResult.setText("Clicked Cancel"))
                    .show();
        });
    }
}
