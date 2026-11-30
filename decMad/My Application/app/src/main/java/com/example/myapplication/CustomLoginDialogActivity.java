package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CustomLoginDialogActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Custom Login Dialog");
        setContentView(R.layout.activity_custom_login_dialog);

        Button btnAction = findViewById(R.id.btnAction);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAction.setOnClickListener(v -> {
            View dialogView = getLayoutInflater().inflate(R.layout.dialog_custom_login, null);
            EditText etUser = dialogView.findViewById(R.id.etDialogUser);
            EditText etPass = dialogView.findViewById(R.id.etDialogPass);

            new AlertDialog.Builder(this)
                    .setTitle("Login")
                    .setView(dialogView)
                    .setPositiveButton("Login", (d, w) -> {
                        String u = etUser.getText().toString().trim();
                        String p = etPass.getText().toString().trim();
                        tvResult.setText("Entered: " + u + " / " + p);
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}
