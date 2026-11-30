package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginFormActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Login Form");
        setContentView(R.layout.activity_login_form);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvStatus = findViewById(R.id.tvStatus);

        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            if (user.equals("admin") && pass.equals("1234")) {
                tvStatus.setText("Login Successful!");
            } else if (user.isEmpty() || pass.isEmpty()) {
                tvStatus.setText("Please fill all fields.");
            } else {
                tvStatus.setText("Invalid Username or Password.");
            }
        });
    }
}
