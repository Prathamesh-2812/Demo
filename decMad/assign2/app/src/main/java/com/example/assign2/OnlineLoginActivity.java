package com.example.assign2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OnlineLoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin, btnClear;
    private TextView tvLoginStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnClear = findViewById(R.id.btnClear);
        tvLoginStatus = findViewById(R.id.tvLoginStatus);

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty()) {
                Toast.makeText(this, "Please enter username!", Toast.LENGTH_SHORT).show();
                tvLoginStatus.setText("Status: Username field is empty");
                tvLoginStatus.setTextColor(0xFFD32F2F);
            } else if (password.isEmpty()) {
                Toast.makeText(this, "Please enter password!", Toast.LENGTH_SHORT).show();
                tvLoginStatus.setText("Status: Password field is empty");
                tvLoginStatus.setTextColor(0xFFD32F2F);
            } else {
                Toast.makeText(this, "Login Successful! Welcome, " + username, Toast.LENGTH_LONG).show();
                tvLoginStatus.setText("Status: Logged in as " + username);
                tvLoginStatus.setTextColor(0xFF388E3C);
            }
        });

        btnClear.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            tvLoginStatus.setText("Status: Please enter credentials");
            tvLoginStatus.setTextColor(0xFF757575);
            Toast.makeText(this, "Fields cleared", Toast.LENGTH_SHORT).show();
        });
    }
}
