package com.example.assign4;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Practical 4: Custom Login System
 * Creates a Custom Dialog containing Username and Password.
 * Validates credentials and displays a welcome message after successful login.
 */
public class CustomLoginActivity extends AppCompatActivity {

    private Button btnOpenLoginDialog;
    private TextView tvLoginStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_login);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Custom Login System");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnOpenLoginDialog = findViewById(R.id.btnOpenLoginDialog);
        tvLoginStatus = findViewById(R.id.tvLoginStatus);

        btnOpenLoginDialog.setOnClickListener(v -> showLoginCustomDialog());
    }

    private void showLoginCustomDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_custom_login);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.90),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        EditText etLoginUsername = dialog.findViewById(R.id.etLoginUsername);
        EditText etLoginPassword = dialog.findViewById(R.id.etLoginPassword);
        Button btnLoginCancel = dialog.findViewById(R.id.btnLoginCancel);
        Button btnLoginSubmit = dialog.findViewById(R.id.btnLoginSubmit);

        btnLoginCancel.setOnClickListener(v -> dialog.dismiss());

        btnLoginSubmit.setOnClickListener(v -> {
            String username = etLoginUsername.getText().toString().trim();
            String password = etLoginPassword.getText().toString().trim();

            if (username.isEmpty()) {
                etLoginUsername.setError("Please enter username");
                return;
            }
            if (password.isEmpty()) {
                etLoginPassword.setError("Please enter password");
                return;
            }

            // Credential validation: accept "admin" / "1234" or any user with min 4 chars password
            if ((username.equalsIgnoreCase("admin") && password.equals("1234")) || password.length() >= 4) {
                dialog.dismiss();

                String currentTime = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
                String welcomeMessage = "LOGIN SUCCESSFUL!\n" +
                        "------------------------------------\n" +
                        "Welcome back, " + username + "!\n" +
                        "Access Level: Student / Administrator\n" +
                        "Logged in at: " + currentTime + "\n" +
                        "Session Status: Authenticated & Active";

                tvLoginStatus.setText(welcomeMessage);
                Toast.makeText(CustomLoginActivity.this, "Welcome " + username + "! Login Successful.", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(CustomLoginActivity.this, "Invalid credentials! Password must be at least 4 characters.", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
