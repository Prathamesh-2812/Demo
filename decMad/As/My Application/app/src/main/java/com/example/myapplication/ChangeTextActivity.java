package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ChangeTextActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Change Text");
        setContentView(R.layout.activity_change_text);

        TextView tvMessage = findViewById(R.id.tvMessage);
        Button btnChange = findViewById(R.id.btnChange);

        btnChange.setOnClickListener(v -> tvMessage.setText("Text Changed Successfully!"));
    }
}
