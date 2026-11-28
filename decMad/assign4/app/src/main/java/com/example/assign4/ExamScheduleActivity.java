package com.example.assign4;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

/**
 * Practical 17: Exam Schedule Application
 * Creates an application to select examination date and time using DatePickerDialog
 * and TimePickerDialog.
 */
public class ExamScheduleActivity extends AppCompatActivity {

    private Spinner spExamSubject;
    private EditText etExamHall;
    private Button btnPickExamDate, btnPickExamTime, btnGenerateExamSchedule;
    private TextView tvExamDate, tvExamTime, tvOfficialExamSchedule;

    private String examDate = "";
    private String examTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_schedule);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Exam Schedule Application");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        spExamSubject = findViewById(R.id.spExamSubject);
        etExamHall = findViewById(R.id.etExamHall);
        btnPickExamDate = findViewById(R.id.btnPickExamDate);
        btnPickExamTime = findViewById(R.id.btnPickExamTime);
        btnGenerateExamSchedule = findViewById(R.id.btnGenerateExamSchedule);
        tvExamDate = findViewById(R.id.tvExamDate);
        tvExamTime = findViewById(R.id.tvExamTime);
        tvOfficialExamSchedule = findViewById(R.id.tvOfficialExamSchedule);

        String[] subjects = {
                "Mobile Application Development (MAD - 22617)",
                "Emerging Trends in Computer Tech (ETI - 22618)",
                "Programming with Python (PWP - 22616)",
                "Network & Information Security (NIS - 22620)"
        };
        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, subjects);
        spExamSubject.setAdapter(subjectAdapter);

        // DatePickerDialog for Exam Date
        btnPickExamDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int y = calendar.get(Calendar.YEAR);
            int m = calendar.get(Calendar.MONTH);
            int d = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                examDate = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, month + 1, year);
                tvExamDate.setText(examDate);
            }, y, m, d);
            dpd.show();
        });

        // TimePickerDialog for Exam Time
        btnPickExamTime.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int h = calendar.get(Calendar.HOUR_OF_DAY);
            int min = calendar.get(Calendar.MINUTE);

            TimePickerDialog tpd = new TimePickerDialog(this, (view, hourOfDay, minute) -> {
                String period = (hourOfDay >= 12) ? "PM" : "AM";
                int h12 = (hourOfDay > 12) ? hourOfDay - 12 : (hourOfDay == 0 ? 12 : hourOfDay);
                examTime = String.format(Locale.getDefault(), "%02d:%02d %s", h12, minute, period);
                tvExamTime.setText(examTime);
            }, h, min, false);
            tpd.show();
        });

        // Generate Hall Ticket / Schedule
        btnGenerateExamSchedule.setOnClickListener(v -> {
            String hall = etExamHall.getText().toString().trim();
            if (hall.isEmpty()) {
                etExamHall.setError("Enter exam hall / lab name");
                return;
            }
            if (examDate.isEmpty()) {
                Toast.makeText(this, "Please select examination date", Toast.LENGTH_SHORT).show();
                return;
            }
            if (examTime.isEmpty()) {
                Toast.makeText(this, "Please select examination time", Toast.LENGTH_SHORT).show();
                return;
            }

            String subject = spExamSubject.getSelectedItem().toString();

            String hallTicket = "OFFICIAL EXAMINATION HALL TICKET\n" +
                    "------------------------------------\n" +
                    "Seat / PRN: 2026-EXAM-" + (int)(Math.random() * 9000 + 1000) + "\n" +
                    "Subject: " + subject + "\n" +
                    "Exam Date: " + examDate + "\n" +
                    "Reporting Time: " + examTime + "\n" +
                    "Exam Hall: " + hall + "\n" +
                    "Duration: 3 Hours (100 Marks)\n" +
                    "Status: Hall Ticket Verified & Scheduled";

            tvOfficialExamSchedule.setText(hallTicket);
            Toast.makeText(this, "Exam Schedule Generated Successfully!", Toast.LENGTH_SHORT).show();
        });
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
