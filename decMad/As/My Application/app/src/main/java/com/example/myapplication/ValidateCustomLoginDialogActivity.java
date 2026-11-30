package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ValidateCustomLoginDialogActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Validate Custom Login");
        setContentView(R.layout.activity_validate_custom_login_dialog);

        Button btnAction = findViewById(R.id.btnAction);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAction.setOnClickListener(v -> {
            View dialogView = getLayoutInflater().inflate(R.layout.dialog_custom_login, null);
            EditText etUser = dialogView.findViewById(R.id.etDialogUser);
            EditText etPass = dialogView.findViewById(R.id.etDialogPass);

            new AlertDialog.Builder(this)
                    .setTitle("Login (admin / 1234)")
                    .setView(dialogView)
                    .setPositiveButton("Login", (d, w) -> {
                        String u = etUser.getText().toString().trim();
                        String p = etPass.getText().toString().trim();
                        if (u.equals("admin") && p.equals("1234")) {
                            tvResult.setText("Validation Passed: Welcome admin!");
                            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
                        } else {
                            tvResult.setText("Validation Failed!");
                            Toast.makeText(this, "Invalid Credentials!", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}
