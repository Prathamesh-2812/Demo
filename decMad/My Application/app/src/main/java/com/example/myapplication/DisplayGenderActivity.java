package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayGenderActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Display Gender");
        setContentView(R.layout.activity_display_gender);

        RadioGroup rgGender = findViewById(R.id.rgGender);
        Button btnShow = findViewById(R.id.btnShow);
        TextView tvGender = findViewById(R.id.tvGender);

        btnShow.setOnClickListener(v -> {
            int id = rgGender.getCheckedRadioButtonId();
            if (id == -1) {
                tvGender.setText("Please select a gender");
            } else {
                RadioButton rb = findViewById(id);
                tvGender.setText("Selected Gender: " + rb.getText());
            }
        });
    }
}
