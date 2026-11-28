package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentAdmissionActivity extends AppCompatActivity {
    private Button btnAdmSubmit;

    private EditText etAdmName, etAdmRoll, etAdmEmail, etAdmDept;
    private RadioGroup rgAdmGender;

    private TextView tvAdmResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_admission);

        etAdmName = findViewById(R.id.etAdmName);
        etAdmRoll = findViewById(R.id.etAdmRoll);
        etAdmEmail = findViewById(R.id.etAdmEmail);
        etAdmDept = findViewById(R.id.etAdmDept);
        rgAdmGender = findViewById(R.id.rgAdmGender);
        btnAdmSubmit = findViewById(R.id.btnAdmSubmit);
        tvAdmResult = findViewById(R.id.tvAdmResult);


        btnAdmSubmit.setOnClickListener(v -> {
            String name = etAdmName.getText().toString().trim();
            String roll = etAdmRoll.getText().toString().trim();
            String email = etAdmEmail.getText().toString().trim();
            String dept = etAdmDept.getText().toString().trim();

            if (name.isEmpty() || roll.isEmpty() || email.isEmpty() || dept.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedId = rgAdmGender.getCheckedRadioButtonId();
            if (checkedId == -1) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedId);
            String gender = rb.getText().toString();

            StringBuilder sb = new StringBuilder();
            sb.append("=== Admission Form Submitted ===\n\n");
            sb.append("Student Name : ").append(name).append("\n");
            sb.append("Roll Number  : ").append(roll).append("\n");
            sb.append("Email ID     : ").append(email).append("\n");
            sb.append("Gender       : ").append(gender).append("\n");
            sb.append("Department   : ").append(dept);

            tvAdmResult.setText(sb.toString());
            tvAdmResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Admission Details Submitted!", Toast.LENGTH_SHORT).show();
        });

    }
}

