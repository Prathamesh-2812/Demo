package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GenderSelectionActivity extends AppCompatActivity {
    private Button btnSubmitGender;

    private RadioGroup rgGender;

    private TextView tvGenderResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gender_selection);

        rgGender = findViewById(R.id.rgGender);
        btnSubmitGender = findViewById(R.id.btnSubmitGender);
        tvGenderResult = findViewById(R.id.tvGenderResult);


        btnSubmitGender.setOnClickListener(v -> {
            int selectedId = rgGender.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show();
                tvGenderResult.setText("");
            } else {
                RadioButton rbSelected = findViewById(selectedId);
                String gender = rbSelected.getText().toString();
                tvGenderResult.setText("Selected Gender: " + gender);
                Toast.makeText(this, "Gender: " + gender, Toast.LENGTH_SHORT).show();
            }
        });

    }
}

