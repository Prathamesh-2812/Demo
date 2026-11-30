package com.example.assign2;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class FormValidationActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnValidate;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_validation);

        rootLayout = findViewById(R.id.rootLayout);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnValidate = findViewById(R.id.btnValidate);

        btnValidate.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (TextUtils.isEmpty(email)) {
                Toast.makeText(this, "Please enter an email address!", Toast.LENGTH_SHORT).show();
                etEmail.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Invalid email format! Example: name@domain.com", Toast.LENGTH_SHORT).show();
                etEmail.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Please enter a password!", Toast.LENGTH_SHORT).show();
                etPassword.requestFocus();
                return;
            }

            if (password.length() < 6) {
                Toast.makeText(this, "Password must be at least 6 characters!", Toast.LENGTH_SHORT).show();
                etPassword.requestFocus();
                return;
            }

            Snackbar.make(rootLayout, "Form validated successfully for " + email + " ✔️", Snackbar.LENGTH_LONG).show();
        });
    }
}
