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

public class CourseSelectionActivity extends AppCompatActivity {
    private Button btnSubmitCourse;

    private EditText etCourseStudentName, etCourseStudentEmail;
    private RadioGroup rgMainCourse;
    private CheckBox cbExtraCyber, cbExtraCloud, cbExtraAI, cbExtraDataScience;

    private TextView tvCourseResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_selection);

        etCourseStudentName = findViewById(R.id.etCourseStudentName);
        etCourseStudentEmail = findViewById(R.id.etCourseStudentEmail);
        rgMainCourse = findViewById(R.id.rgMainCourse);
        cbExtraCyber = findViewById(R.id.cbExtraCyber);
        cbExtraCloud = findViewById(R.id.cbExtraCloud);
        cbExtraAI = findViewById(R.id.cbExtraAI);
        cbExtraDataScience = findViewById(R.id.cbExtraDataScience);
        btnSubmitCourse = findViewById(R.id.btnSubmitCourse);
        tvCourseResult = findViewById(R.id.tvCourseResult);


        btnSubmitCourse.setOnClickListener(v -> {
            String name = etCourseStudentName.getText().toString().trim();
            String email = etCourseStudentEmail.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please enter Name and Email", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedCourse = rgMainCourse.getCheckedRadioButtonId();
            if (checkedCourse == -1) {
                Toast.makeText(this, "Please select a main degree program", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedCourse);
            String course = rb.getText().toString();

            ArrayList<String> electives = new ArrayList<>();
            if (cbExtraCyber.isChecked()) electives.add("Cyber Security");
            if (cbExtraCloud.isChecked()) electives.add("Cloud Computing");
            if (cbExtraAI.isChecked()) electives.add("Artificial Intelligence");
            if (cbExtraDataScience.isChecked()) electives.add("Data Science & Analytics");

            StringBuilder sb = new StringBuilder();
            sb.append("=== Course Enrollment Summary ===\n\n");
            sb.append("Student Name : ").append(name).append("\n");
            sb.append("Email ID     : ").append(email).append("\n");
            sb.append("Degree/Course: ").append(course).append("\n");
            sb.append("Electives Selected:\n");
            if (electives.isEmpty()) {
                sb.append("â€¢ None selected\n");
            } else {
                for (String el : electives) {
                    sb.append("â€¢ ").append(el).append("\n");
                }
            }

            tvCourseResult.setText(sb.toString().trim());
            tvCourseResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Course Enrolled!", Toast.LENGTH_SHORT).show();
        });

    }
}

