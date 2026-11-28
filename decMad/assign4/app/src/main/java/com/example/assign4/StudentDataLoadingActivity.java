package com.example.assign4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 7: Student Data Loading Screen
 * Creates an application using ProgressBar to simulate loading student information.
 * Displays a completion message after loading.
 */
public class StudentDataLoadingActivity extends AppCompatActivity {

    private Button btnLoadStudentData;
    private LinearLayout layoutProgress, layoutStudentCard;
    private ProgressBar pbStudentLoading;
    private TextView tvProgressPercent, tvCompletionHeader, tvStudentRecordDetails;

    private int progressStatus = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_data_loading);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Student Data Loading");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnLoadStudentData = findViewById(R.id.btnLoadStudentData);
        layoutProgress = findViewById(R.id.layoutProgress);
        layoutStudentCard = findViewById(R.id.layoutStudentCard);
        pbStudentLoading = findViewById(R.id.pbStudentLoading);
        tvProgressPercent = findViewById(R.id.tvProgressPercent);
        tvCompletionHeader = findViewById(R.id.tvCompletionHeader);
        tvStudentRecordDetails = findViewById(R.id.tvStudentRecordDetails);

        btnLoadStudentData.setOnClickListener(v -> simulateDataLoading());
    }

    private void simulateDataLoading() {
        btnLoadStudentData.setEnabled(false);
        layoutStudentCard.setVisibility(View.GONE);
        layoutProgress.setVisibility(View.VISIBLE);
        progressStatus = 0;
        pbStudentLoading.setProgress(0);

        new Thread(() -> {
            while (progressStatus < 100) {
                progressStatus += 5;
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                handler.post(() -> {
                    pbStudentLoading.setProgress(progressStatus);
                    tvProgressPercent.setText("Fetching records from database: " + progressStatus + "%");
                });
            }

            handler.post(() -> {
                layoutProgress.setVisibility(View.GONE);
                layoutStudentCard.setVisibility(View.VISIBLE);
                btnLoadStudentData.setEnabled(true);

                tvCompletionHeader.setText("Student Data Loading Completed Successfully!");
                String details = "ACADEMIC RECORD SHEET\n" +
                        "------------------------------------\n" +
                        "PRN: 20261042\n" +
                        "Student Name: Rahul Sharma\n" +
                        "Department: Computer Engineering\n" +
                        "Semester: 6th Semester (Final Year)\n" +
                        "CGPA: 9.42 / 10.0\n" +
                        "Status: All Subjects Cleared with Distinction";
                tvStudentRecordDetails.setText(details);

                Toast.makeText(StudentDataLoadingActivity.this, "Data Loading Completed!", Toast.LENGTH_SHORT).show();
            });
        }).start();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
