package com.example.assign3;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CollegeInformationActivity extends AppCompatActivity {

    private TextView tvCollegeSectionHeader;
    private TextView tvCollegeContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_college_information);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("College Information App");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvCollegeSectionHeader = findViewById(R.id.tvCollegeSectionHeader);
        tvCollegeContent = findViewById(R.id.tvCollegeContent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_pract9, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menu_departments) {
            tvCollegeSectionHeader.setText("Academic Departments");
            tvCollegeContent.setText("1. Computer Science & Engineering (Intake: 180)\n2. Information Technology (Intake: 120)\n3. Artificial Intelligence & Data Science (Intake: 60)\n4. Electronics & Telecommunication (Intake: 120)\n5. Mechanical Engineering (Intake: 60)");
            Toast.makeText(this, "Departments Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_courses) {
            tvCollegeSectionHeader.setText("Courses & Degree Programs");
            tvCollegeContent.setText("• B.Tech: 4-Year Undergraduate Degree\n• M.Tech: 2-Year Postgraduate Specialization\n• Ph.D: Doctoral Research Programs\n• Polytechnic Diploma in Engineering");
            Toast.makeText(this, "Courses Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_facilities) {
            tvCollegeSectionHeader.setText("Campus Facilities");
            tvCollegeContent.setText("• Central Digital Library with 50,000+ volumes & IEEE Access\n• 24x7 High-Speed Wi-Fi & Advanced GPU Computing Labs\n• Olympic-size Sports Complex, Gym & Indoor Badminton\n• Secure On-campus Hostels & Hygienic Cafeteria");
            Toast.makeText(this, "Facilities Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_about_college) {
            tvCollegeSectionHeader.setText("About College");
            tvCollegeContent.setText("Government Autonomous Institute of Technology\nAccredited with NAAC 'A++' Grade (CGPA: 3.75)\nApproved by AICTE New Delhi\nAffiliated to State Technological University\nEstablished: 1983 | 40+ Years of Academic Excellence.");
            Toast.makeText(this, "About College Selected", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
