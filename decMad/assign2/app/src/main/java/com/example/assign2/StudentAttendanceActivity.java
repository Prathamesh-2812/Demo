package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class StudentAttendanceActivity extends AppCompatActivity {

    private ToggleButton tbStudent1, tbStudent2, tbStudent3;
    private TextView tvStatus1, tvStatus2, tvStatus3;
    private Button btnAttendanceSummary;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_attendance);

        rootLayout = findViewById(R.id.rootLayout);

        tbStudent1 = findViewById(R.id.tbStudent1);
        tbStudent2 = findViewById(R.id.tbStudent2);
        tbStudent3 = findViewById(R.id.tbStudent3);

        tvStatus1 = findViewById(R.id.tvStatus1);
        tvStatus2 = findViewById(R.id.tvStatus2);
        tvStatus3 = findViewById(R.id.tvStatus3);

        btnAttendanceSummary = findViewById(R.id.btnAttendanceSummary);

        setupAttendanceRow(tbStudent1, tvStatus1, "Aryan Kulkarni (Roll 101)");
        setupAttendanceRow(tbStudent2, tvStatus2, "Bhavna Deshmukh (Roll 102)");
        setupAttendanceRow(tbStudent3, tvStatus3, "Chirag Mehta (Roll 103)");

        btnAttendanceSummary.setOnClickListener(v -> {
            int presentCount = 0;
            if (tbStudent1.isChecked()) presentCount++;
            if (tbStudent2.isChecked()) presentCount++;
            if (tbStudent3.isChecked()) presentCount++;
            int absentCount = 3 - presentCount;

            Toast.makeText(this, "Attendance Summary: " + presentCount + " Present, " + absentCount + " Absent", Toast.LENGTH_LONG).show();
        });
    }

    private void setupAttendanceRow(ToggleButton tb, TextView statusView, String studentInfo) {
        tb.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                statusView.setText(studentInfo.split(" ")[0] + " • PRESENT");
                statusView.setTextColor(0xFF2E7D32);
                Snackbar.make(rootLayout, studentInfo + " marked PRESENT", Snackbar.LENGTH_SHORT).show();
            } else {
                statusView.setText(studentInfo.split(" ")[0] + " • ABSENT");
                statusView.setTextColor(0xFFD32F2F);
                Snackbar.make(rootLayout, studentInfo + " marked ABSENT", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
