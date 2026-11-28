package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UserRegistrationActivity extends AppCompatActivity {

    private EditText etRegUsername, etRegEmail, etRegPassword, etRegConfirmPassword;
    private Button btnRegister, btnRegClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_registration);

        etRegUsername = findViewById(R.id.etRegUsername);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        etRegConfirmPassword = findViewById(R.id.etRegConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnRegClear = findViewById(R.id.btnRegClear);

        btnRegister.setOnClickListener(v -> {
            String username = etRegUsername.getText().toString().trim();
            String email = etRegEmail.getText().toString().trim();
            String password = etRegPassword.getText().toString().trim();
            String confirmPassword = etRegConfirmPassword.getText().toString().trim();

            if (username.isEmpty()) {
                Toast.makeText(this, "Validation Error: Username cannot be empty!", Toast.LENGTH_SHORT).show();
                etRegUsername.requestFocus();
            } else if (email.isEmpty()) {
                Toast.makeText(this, "Validation Error: Email address cannot be empty!", Toast.LENGTH_SHORT).show();
                etRegEmail.requestFocus();
            } else if (password.isEmpty()) {
                Toast.makeText(this, "Validation Error: Password cannot be empty!", Toast.LENGTH_SHORT).show();
                etRegPassword.requestFocus();
            } else if (confirmPassword.isEmpty()) {
                Toast.makeText(this, "Validation Error: Please confirm your password!", Toast.LENGTH_SHORT).show();
                etRegConfirmPassword.requestFocus();
            } else if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Validation Error: Passwords do not match!", Toast.LENGTH_SHORT).show();
                etRegConfirmPassword.requestFocus();
            } else {
                Toast.makeText(this, "Registration Successful! Welcome, " + username + " 🎉", Toast.LENGTH_LONG).show();
            }
        });

        btnRegClear.setOnClickListener(v -> {
            etRegUsername.setText("");
            etRegEmail.setText("");
            etRegPassword.setText("");
            etRegConfirmPassword.setText("");
            Toast.makeText(this, "Registration form cleared", Toast.LENGTH_SHORT).show();
        });
    }
}
