package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeMessageActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Welcome Message");
        setContentView(R.layout.activity_welcome_message);

        EditText etName = findViewById(R.id.etName);
        Button btnShow = findViewById(R.id.btnShow);
        TextView tvWelcome = findViewById(R.id.tvWelcome);

        btnShow.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                tvWelcome.setText("Please enter your name.");
            } else {
                tvWelcome.setText("Welcome, " + name + "!");
            }
        });
    }
}
