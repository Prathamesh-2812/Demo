package com.example.assi1;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private Button btnLogin;

    private EditText etUsername, etPassword;

    private TextView tvLoginStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvLoginStatus = findViewById(R.id.tvLoginStatus);


        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                tvLoginStatus.setText("Username and Password cannot be empty");
                tvLoginStatus.setTextColor(Color.RED);
                return;
            }

            if (user.equals("admin") && pass.equals("1234")) {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
                tvLoginStatus.setText("Login Successful! Welcome, " + user);
                tvLoginStatus.setTextColor(Color.parseColor("#2E7D32"));
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                tvLoginStatus.setText("Invalid Username or Password!");
                tvLoginStatus.setTextColor(Color.RED);
            }
        });

    }
}

