package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AlertDialogImageViewActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("ImageView in AlertDialog");
        setContentView(R.layout.activity_alert_dialog_image_view);

        Button btnAction = findViewById(R.id.btnAction);
        btnAction.setOnClickListener(v -> {
            View imgView = getLayoutInflater().inflate(R.layout.dialog_image, null);
            new AlertDialog.Builder(this)
                    .setTitle("Image Preview")
                    .setView(imgView)
                    .setPositiveButton("Close", null)
                    .show();
        });
    }
}
