package com.example.myapplication;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.Locale;

public class AppointmentDateTimeActivity extends AppCompatActivity {
    private String dateStr = "";
    private String timeStr = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Appointment Date & Time");
        setContentView(R.layout.activity_appointment_date_time);

        Button btnDate = findViewById(R.id.btnDate);
        Button btnTime = findViewById(R.id.btnTime);
        TextView tvAppointment = findViewById(R.id.tvAppointment);

        btnDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                dateStr = String.format(Locale.getDefault(), "%02d/%02d/%04d", d, m + 1, y);
                tvAppointment.setText("Appointment: " + dateStr + " " + timeStr);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnTime.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new TimePickerDialog(this, (view, h, min) -> {
                timeStr = String.format(Locale.getDefault(), "%02d:%02d", h, min);
                tvAppointment.setText("Appointment: " + dateStr + " " + timeStr);
            }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show();
        });
    }
}
