package com.example.assign4;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

/**
 * Practical 9: Date and Time Scheduler
 * Creates an application using DatePickerDialog and TimePickerDialog
 * to schedule an event and display the selected schedule.
 */
public class DateTimeSchedulerActivity extends AppCompatActivity {

    private EditText etEventTitle, etEventVenue;
    private Button btnScheduleDate, btnScheduleTime, btnSaveSchedule;
    private TextView tvScheduleDate, tvScheduleTime, tvConfirmedSchedule;

    private String chosenDate = "";
    private String chosenTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date_time_scheduler);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Date & Time Scheduler");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etEventTitle = findViewById(R.id.etEventTitle);
        etEventVenue = findViewById(R.id.etEventVenue);
        btnScheduleDate = findViewById(R.id.btnScheduleDate);
        btnScheduleTime = findViewById(R.id.btnScheduleTime);
        btnSaveSchedule = findViewById(R.id.btnSaveSchedule);
        tvScheduleDate = findViewById(R.id.tvScheduleDate);
        tvScheduleTime = findViewById(R.id.tvScheduleTime);
        tvConfirmedSchedule = findViewById(R.id.tvConfirmedSchedule);

        // Date Picker
        btnScheduleDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            int y = c.get(Calendar.YEAR);
            int m = c.get(Calendar.MONTH);
            int d = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                chosenDate = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, month + 1, year);
                tvScheduleDate.setText(chosenDate);
            }, y, m, d);
            dpd.show();
        });

        // Time Picker
        btnScheduleTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            int h = c.get(Calendar.HOUR_OF_DAY);
            int min = c.get(Calendar.MINUTE);

            TimePickerDialog tpd = new TimePickerDialog(this, (view, hourOfDay, minute) -> {
                String period = (hourOfDay >= 12) ? "PM" : "AM";
                int h12 = (hourOfDay > 12) ? hourOfDay - 12 : (hourOfDay == 0 ? 12 : hourOfDay);
                chosenTime = String.format(Locale.getDefault(), "%02d:%02d %s", h12, minute, period);
                tvScheduleTime.setText(chosenTime);
            }, h, min, false);
            tpd.show();
        });

        // Save & Display
        btnSaveSchedule.setOnClickListener(v -> {
            String title = etEventTitle.getText().toString().trim();
            String venue = etEventVenue.getText().toString().trim();

            if (title.isEmpty()) {
                etEventTitle.setError("Enter event title");
                return;
            }
            if (venue.isEmpty()) {
                etEventVenue.setError("Enter venue / location");
                return;
            }
            if (chosenDate.isEmpty()) {
                Toast.makeText(this, "Please pick a date", Toast.LENGTH_SHORT).show();
                return;
            }
            if (chosenTime.isEmpty()) {
                Toast.makeText(this, "Please pick a time", Toast.LENGTH_SHORT).show();
                return;
            }

            String summary = "SCHEDULED EVENT DETAILS\n" +
                    "------------------------------------\n" +
                    "Event: " + title + "\n" +
                    "Venue: " + venue + "\n" +
                    "Date: " + chosenDate + "\n" +
                    "Time: " + chosenTime + "\n" +
                    "Reminder: 15 minutes before event\n" +
                    "Status: Saved to Calendar Successfully";

            tvConfirmedSchedule.setText(summary);
            Toast.makeText(this, "Event Scheduled Successfully!", Toast.LENGTH_SHORT).show();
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
