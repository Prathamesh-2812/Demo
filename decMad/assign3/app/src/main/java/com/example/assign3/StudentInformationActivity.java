package com.example.assign3;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StudentInformationActivity extends AppCompatActivity {

    private TextView tvSectionTitle;
    private TextView tvSectionContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_information);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Student Info App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvSectionTitle = findViewById(R.id.tvSectionTitle);
        tvSectionContent = findViewById(R.id.tvSectionContent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract1, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menu_home) {
            tvSectionTitle.setText("Home Screen");
            tvSectionContent.setText("Welcome to the Student Information Portal!\n\nUse the Options Menu to navigate between Student Details, About info, or Exit.");
            Toast.makeText(this, "Home Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_student_details) {
            tvSectionTitle.setText("Student Details");
            tvSectionContent.setText("Name: Rahul Sharma\nRoll No: 1042\nPRN: 2024BIT042\nDepartment: Computer Science & Engineering\nYear: Third Year (TY)\nSemester: Sem VI\nCGPA: 8.92");
            Toast.makeText(this, "Displaying Student Details", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_about) {
            tvSectionTitle.setText("About Application");
            tvSectionContent.setText("Student Information Management Application\nVersion: 1.0\nDemonstrating Android Options Menu with multiple views.\nDeveloped for Mobile App Development Practical.");
            Toast.makeText(this, "About Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_exit) {
            Toast.makeText(this, "Exiting Student Info App...", Toast.LENGTH_SHORT).show();
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
