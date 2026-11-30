package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HobbiesSelectionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Hobbies Selection");
        setContentView(R.layout.activity_hobbies_selection);

        CheckBox cbReading = findViewById(R.id.cbReading);
        CheckBox cbMusic = findViewById(R.id.cbMusic);
        CheckBox cbSports = findViewById(R.id.cbSports);
        CheckBox cbCoding = findViewById(R.id.cbCoding);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        TextView tvHobbies = findViewById(R.id.tvHobbies);

        btnSubmit.setOnClickListener(v -> {
            StringBuilder sb = new StringBuilder("Selected Hobbies: ");
            if (cbReading.isChecked()) sb.append("Reading ");
            if (cbMusic.isChecked()) sb.append("Music ");
            if (cbSports.isChecked()) sb.append("Sports ");
            if (cbCoding.isChecked()) sb.append("Coding ");
            tvHobbies.setText(sb.toString());
        });
    }
}
