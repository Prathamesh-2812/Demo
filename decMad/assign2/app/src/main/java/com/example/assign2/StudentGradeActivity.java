package com.example.assign2;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StudentGradeActivity extends AppCompatActivity {

    private EditText etStudentMarks;
    private Button btnEvaluateGrade;
    private TextView tvGradeResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_grade);

        etStudentMarks = findViewById(R.id.etStudentMarks);
        btnEvaluateGrade = findViewById(R.id.btnEvaluateGrade);
        tvGradeResult = findViewById(R.id.tvGradeResult);

        btnEvaluateGrade.setOnClickListener(v -> {
            String marksStr = etStudentMarks.getText().toString().trim();
            if (TextUtils.isEmpty(marksStr)) {
                Toast.makeText(this, "Please enter marks!", Toast.LENGTH_SHORT).show();
                return;
            }

            int marks;
            try {
                marks = Integer.parseInt(marksStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number entered!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (marks < 0 || marks > 100) {
                Toast.makeText(this, "Marks must be between 0 and 100!", Toast.LENGTH_SHORT).show();
                return;
            }

            String grade;
            if (marks >= 75) {
                grade = "Distinction (Grade: A+) 🏆";
                Toast.makeText(this, "Congratulations! Distinction!", Toast.LENGTH_SHORT).show();
            } else if (marks >= 60) {
                grade = "First Class (Grade: A) 🌟";
                Toast.makeText(this, "Great! First Class!", Toast.LENGTH_SHORT).show();
            } else if (marks >= 40) {
                grade = "Pass Class (Grade: B) 👍";
                Toast.makeText(this, "You have Passed!", Toast.LENGTH_SHORT).show();
            } else {
                grade = "Failed (Grade: F) ❌";
                Toast.makeText(this, "Failed! Better luck next time.", Toast.LENGTH_SHORT).show();
            }

            tvGradeResult.setText("Marks: " + marks + "/100\nResult: " + grade);
        });
    }
}
