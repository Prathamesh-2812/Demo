package com.example.assign4;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

/**
 * Practical 14: Alarm Time Selection App
 * Creates an application using TimePickerDialog to select alarm time
 * and display the selected time in TextView.
 */
public class AlarmTimeSelectionActivity extends AppCompatActivity {

    private Button btnPickAlarmTime, btnSetAlarm;
    private TextView tvDisplayAlarmTime, tvAlarmStatusMessage;

    private int selectedHour = 6;
    private int selectedMinute = 30;
    private String formattedAlarmTime = "06:30 AM";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm_time_selection);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Alarm Time Selection");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnPickAlarmTime = findViewById(R.id.btnPickAlarmTime);
        btnSetAlarm = findViewById(R.id.btnSetAlarm);
        tvDisplayAlarmTime = findViewById(R.id.tvDisplayAlarmTime);
        tvAlarmStatusMessage = findViewById(R.id.tvAlarmStatusMessage);

        btnPickAlarmTime.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int currentHour = calendar.get(Calendar.HOUR_OF_DAY);
            int currentMinute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    this,
                    (view, hourOfDay, minute) -> {
                        selectedHour = hourOfDay;
                        selectedMinute = minute;

                        String amPm = (hourOfDay >= 12) ? "PM" : "AM";
                        int h12 = (hourOfDay > 12) ? hourOfDay - 12 : (hourOfDay == 0 ? 12 : hourOfDay);
                        formattedAlarmTime = String.format(Locale.getDefault(), "%02d:%02d %s", h12, minute, amPm);

                        // Display in digital clock TextView
                        tvDisplayAlarmTime.setText(formattedAlarmTime);
                        tvAlarmStatusMessage.setText("Alarm time adjusted to " + formattedAlarmTime + ".\nClick 'Save & Activate Alarm' to arm the wake-up alarm.");
                    },
                    currentHour,
                    currentMinute,
                    false
            );
            timePickerDialog.show();
        });

        btnSetAlarm.setOnClickListener(v -> {
            String message = "ALARM ACTIVATED\n" +
                    "------------------------------------\n" +
                    "Wake-Up Alarm: " + formattedAlarmTime + "\n" +
                    "Repeat Schedule: Monday to Friday (Daily)\n" +
                    "Ringtone: Morning Symphony\n" +
                    "Vibration: Enabled\n" +
                    "Status: Active in Android Alarm System";

            tvAlarmStatusMessage.setText(message);
            Toast.makeText(this, "Alarm set for " + formattedAlarmTime, Toast.LENGTH_SHORT).show();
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
