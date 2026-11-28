package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class StudentRegistrationActivity extends AppCompatActivity {
    private Button btnRegister;

    private EditText etStudentName, etRollNo;
    private RadioGroup rgRegGender;
    private CheckBox cbSubAndroid, cbSubJava, cbSubPython, cbSubDatabase;

    private TextView tvRegistrationResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_registration);

        etStudentName = findViewById(R.id.etStudentName);
        etRollNo = findViewById(R.id.etRollNo);
        rgRegGender = findViewById(R.id.rgRegGender);
        cbSubAndroid = findViewById(R.id.cbSubAndroid);
        cbSubJava = findViewById(R.id.cbSubJava);
        cbSubPython = findViewById(R.id.cbSubPython);
        cbSubDatabase = findViewById(R.id.cbSubDatabase);
        btnRegister = findViewById(R.id.btnRegister);
        tvRegistrationResult = findViewById(R.id.tvRegistrationResult);


        btnRegister.setOnClickListener(v -> {
            String name = etStudentName.getText().toString().trim();
            String roll = etRollNo.getText().toString().trim();

            if (name.isEmpty() || roll.isEmpty()) {
                Toast.makeText(this, "Please enter Name and Roll Number", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedGenderId = rgRegGender.getCheckedRadioButtonId();
            if (selectedGenderId == -1) {
                Toast.makeText(this, "Please select Gender", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rbSelected = findViewById(selectedGenderId);
            String gender = rbSelected.getText().toString();

            ArrayList<String> subjects = new ArrayList<>();
            if (cbSubAndroid.isChecked()) subjects.add("Android Development");
            if (cbSubJava.isChecked()) subjects.add("Java Programming");
            if (cbSubPython.isChecked()) subjects.add("Python Programming");
            if (cbSubDatabase.isChecked()) subjects.add("DBMS");

            if (subjects.isEmpty()) {
                Toast.makeText(this, "Please select at least one subject", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder details = new StringBuilder();
            details.append("Student Registration Successful!\n\n");
            details.append("Name: ").append(name).append("\n");
            details.append("Roll No: ").append(roll).append("\n");
            details.append("Gender: ").append(gender).append("\n");
            details.append("Subjects: ").append(String.join(", ", subjects));

            tvRegistrationResult.setText(details.toString());
            tvRegistrationResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
        });

    }
}

