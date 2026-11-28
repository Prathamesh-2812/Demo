package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ChangeTextActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private Button btnChange;

    private boolean isChanged = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_text);

        tvDisplay = findViewById(R.id.tvDisplay);
        btnChange = findViewById(R.id.btnChange);


        btnChange.setOnClickListener(v -> {
            if (!isChanged) {
                tvDisplay.setText("Text changed successfully!");
                isChanged = true;
            } else {
                tvDisplay.setText("This is initial text.");
                isChanged = false;
            }
        });

    }
}

