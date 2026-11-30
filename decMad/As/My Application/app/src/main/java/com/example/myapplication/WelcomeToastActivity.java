package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeToastActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Welcome Toast");
        setContentView(R.layout.activity_welcome_toast);

        Button btnToast = findViewById(R.id.btnToast);
        btnToast.setOnClickListener(v ->
                Toast.makeText(this, "Welcome to Android!", Toast.LENGTH_SHORT).show()
        );
    }
}
