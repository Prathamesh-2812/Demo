package com.example.assign3;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StudentResultMenuActivity extends AppCompatActivity {

    private TextView tvResultHeader;
    private TextView tvResultContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_result_menu);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Student Result Menu App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvResultHeader = findViewById(R.id.tvResultHeader);
        tvResultContent = findViewById(R.id.tvResultContent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract13, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menu_personal_details) {
            tvResultHeader.setText("Student Profile Details");
            tvResultContent.setText("Student Name: Sakshi Deshmukh\nSeat No: S240189\nPRN: 2024CS089\nBranch: Computer Engineering\nSemester: Sem VI (Academic Year 2024-25)");
            Toast.makeText(this, "Personal Details Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_marks) {
            tvResultHeader.setText("Subject Marks Breakdown");
            tvResultContent.setText("1. Mobile App Development (MAD): 94 / 100\n2. Database Management Systems (DBMS): 88 / 100\n3. Operating Systems (OS): 91 / 100\n4. Cloud Computing & DevOps: 86 / 100\n5. Practical & Project Lab: 98 / 100");
            Toast.makeText(this, "Marks Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_result) {
            tvResultHeader.setText("Final Examination Result");
            tvResultContent.setText("Total Marks: 457 / 500\nPercentage: 91.4 %\nSGPA: 9.65 / 10.0\nGrade: O (Outstanding)\nResult Status: PASSED WITH FIRST CLASS DISTINCTION");
            Toast.makeText(this, "Result Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_result_about) {
            tvResultHeader.setText("Examination Authority");
            tvResultContent.setText("Office of the Controller of Examinations\nEvaluation Scheme: CBCS Credit Based Grading System\nOfficial Transcripts verified by Examination Cell.");
            Toast.makeText(this, "About Selected", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
