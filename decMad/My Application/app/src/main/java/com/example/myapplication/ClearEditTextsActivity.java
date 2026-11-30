package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class ClearEditTextsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Clear EditTexts");
        setContentView(R.layout.activity_clear_edit_texts);

        EditText etFirst = findViewById(R.id.etFirst);
        EditText etSecond = findViewById(R.id.etSecond);
        EditText etThird = findViewById(R.id.etThird);
        Button btnClear = findViewById(R.id.btnClear);

        btnClear.setOnClickListener(v -> {
            etFirst.setText("");
            etSecond.setText("");
            etThird.setText("");
        });
    }
}
