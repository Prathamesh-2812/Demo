package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class HobbiesActivity extends AppCompatActivity {
    private Button btnShowHobbies;

    private CheckBox cbReading, cbCoding, cbSports, cbMusic, cbTraveling;

    private TextView tvHobbiesResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hobbies);

        cbReading = findViewById(R.id.cbReading);
        cbCoding = findViewById(R.id.cbCoding);
        cbSports = findViewById(R.id.cbSports);
        cbMusic = findViewById(R.id.cbMusic);
        cbTraveling = findViewById(R.id.cbTraveling);
        btnShowHobbies = findViewById(R.id.btnShowHobbies);
        tvHobbiesResult = findViewById(R.id.tvHobbiesResult);


        btnShowHobbies.setOnClickListener(v -> {
            ArrayList<String> selected = new ArrayList<>();
            if (cbReading.isChecked()) selected.add("Reading Books");
            if (cbCoding.isChecked()) selected.add("Coding / Programming");
            if (cbSports.isChecked()) selected.add("Playing Sports / Cricket");
            if (cbMusic.isChecked()) selected.add("Listening to Music");
            if (cbTraveling.isChecked()) selected.add("Traveling");

            if (selected.isEmpty()) {
                Toast.makeText(this, "No hobbies selected", Toast.LENGTH_SHORT).show();
                tvHobbiesResult.setText("Selected Hobbies: None");
            } else {
                StringBuilder sb = new StringBuilder("Selected Hobbies:\n");
                for (String hobby : selected) {
                    sb.append("â€¢ ").append(hobby).append("\n");
                }
                tvHobbiesResult.setText(sb.toString().trim());
            }
        });

    }
}

