package com.example.assign4;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * Practical 13: Multiple Date Selection Interface
 * Creates an application to select a starting date and ending date using DatePickerDialogs
 * and display both dates.
 */
public class MultipleDateSelectionActivity extends AppCompatActivity {

    private Button btnSelectStartDate, btnSelectEndDate, btnCalculateDuration;
    private TextView tvDisplayStartDate, tvDisplayEndDate, tvDateRangeSummary;

    private Calendar startCalendar = null;
    private Calendar endCalendar = null;

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multiple_date_selection);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Multiple Date Selection");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnSelectStartDate = findViewById(R.id.btnSelectStartDate);
        btnSelectEndDate = findViewById(R.id.btnSelectEndDate);
        btnCalculateDuration = findViewById(R.id.btnCalculateDuration);
        tvDisplayStartDate = findViewById(R.id.tvDisplayStartDate);
        tvDisplayEndDate = findViewById(R.id.tvDisplayEndDate);
        tvDateRangeSummary = findViewById(R.id.tvDateRangeSummary);

        // Start Date Picker
        btnSelectStartDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            int y = c.get(Calendar.YEAR);
            int m = c.get(Calendar.MONTH);
            int d = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                startCalendar = Calendar.getInstance();
                startCalendar.set(year, month, dayOfMonth, 0, 0, 0);
                tvDisplayStartDate.setText(dateFormat.format(startCalendar.getTime()));
            }, y, m, d);
            dpd.show();
        });

        // End Date Picker
        btnSelectEndDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            int y = c.get(Calendar.YEAR);
            int m = c.get(Calendar.MONTH);
            int d = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dpd = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                endCalendar = Calendar.getInstance();
                endCalendar.set(year, month, dayOfMonth, 0, 0, 0);
                tvDisplayEndDate.setText(dateFormat.format(endCalendar.getTime()));
            }, y, m, d);
            dpd.show();
        });

        // Calculate and display both dates
        btnCalculateDuration.setOnClickListener(v -> {
            if (startCalendar == null) {
                Toast.makeText(this, "Please select starting date first", Toast.LENGTH_SHORT).show();
                return;
            }
            if (endCalendar == null) {
                Toast.makeText(this, "Please select ending date", Toast.LENGTH_SHORT).show();
                return;
            }

            long diffInMillis = endCalendar.getTimeInMillis() - startCalendar.getTimeInMillis();
            if (diffInMillis < 0) {
                Toast.makeText(this, "Error: Ending date cannot be earlier than Starting date!", Toast.LENGTH_SHORT).show();
                return;
            }

            long totalDays = (diffInMillis / (1000 * 60 * 60 * 24)) + 1;

            String summary = "SELECTED DATE RANGE SUMMARY\n" +
                    "------------------------------------\n" +
                    "Starting Date : " + dateFormat.format(startCalendar.getTime()) + "\n" +
                    "Ending Date   : " + dateFormat.format(endCalendar.getTime()) + "\n" +
                    "Total Duration: " + totalDays + " Day(s)\n" +
                    "Status        : Valid Date Interval Selected";

            tvDateRangeSummary.setText(summary);
            Toast.makeText(this, "Both dates recorded: " + totalDays + " days total", Toast.LENGTH_SHORT).show();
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
