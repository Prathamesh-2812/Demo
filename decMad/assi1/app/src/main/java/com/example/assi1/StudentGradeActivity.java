package com.example.assi1;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentGradeActivity extends AppCompatActivity {
    private Button btnCheckGrade;

    private EditText etGradeMarks;

    private TextView tvGradeResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_grade);

        etGradeMarks = findViewById(R.id.etGradeMarks);
        btnCheckGrade = findViewById(R.id.btnCheckGrade);
        tvGradeResult = findViewById(R.id.tvGradeResult);


        btnCheckGrade.setOnClickListener(v -> {
            String input = etGradeMarks.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter student marks", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double marks = Double.parseDouble(input);
                if (marks < 0 || marks > 100) {
                    Toast.makeText(this, "Marks must be between 0 and 100", Toast.LENGTH_SHORT).show();
                    return;
                }

                String grade;
                String remarks;
                int textColor;

                if (marks >= 90) {
                    grade = "Grade: O (Outstanding / A+)";
                    remarks = "Excellent Performance! Keep it up!";
                    textColor = Color.parseColor("#2E7D32");
                } else if (marks >= 80) {
                    grade = "Grade: A (Very Good)";
                    remarks = "Great job! Strong understanding.";
                    textColor = Color.parseColor("#388E3C");
                } else if (marks >= 70) {
                    grade = "Grade: B (Good)";
                    remarks = "Good performance, can achieve higher!";
                    textColor = Color.parseColor("#1976D2");
                } else if (marks >= 60) {
                    grade = "Grade: C (Satisfactory)";
                    remarks = "Fair performance. Practice more.";
                    textColor = Color.parseColor("#F57C00");
                } else if (marks >= 40) {
                    grade = "Grade: D (Pass)";
                    remarks = "Needs improvement to secure good score.";
                    textColor = Color.parseColor("#E65100");
                } else {
                    grade = "Grade: F (Fail)";
                    remarks = "Failed. Need to reappear in examination.";
                    textColor = Color.parseColor("#C62828");
                }

                tvGradeResult.setText(grade + "\n" + remarks);
                tvGradeResult.setTextColor(textColor);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

