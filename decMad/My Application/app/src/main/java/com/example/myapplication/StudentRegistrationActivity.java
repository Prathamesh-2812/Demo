package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class StudentRegistrationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Student Registration");
        setContentView(R.layout.activity_student_registration);

        EditText etName = findViewById(R.id.etName);
        EditText etRoll = findViewById(R.id.etRoll);
        RadioGroup rgGender = findViewById(R.id.rgGender);
        CheckBox cbJava = findViewById(R.id.cbJava);
        CheckBox cbAndroid = findViewById(R.id.cbAndroid);
        CheckBox cbDbms = findViewById(R.id.cbDbms);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvSummary = findViewById(R.id.tvSummary);

        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String roll = etRoll.getText().toString().trim();
            int selectedId = rgGender.getCheckedRadioButtonId();
            String gender = selectedId != -1 ? ((RadioButton) findViewById(selectedId)).getText().toString() : "Not selected";

            StringBuilder subjects = new StringBuilder();
            if (cbJava.isChecked()) subjects.append("Java ");
            if (cbAndroid.isChecked()) subjects.append("Android ");
            if (cbDbms.isChecked()) subjects.append("DBMS ");

            tvSummary.setText("Name: " + name + "\nRoll No: " + roll + "\nGender: " + gender + "\nSubjects: " + subjects);
        });
    }
}
