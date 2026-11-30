package com.example.myapplication;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.Locale;

public class DateAndTimeTextViewActivity extends AppCompatActivity {
    private String dateStr = "--/--/----";
    private String timeStr = "--:--";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Date & Time TextView");
        setContentView(R.layout.activity_date_and_time_textview);

        Button btnDate = findViewById(R.id.btnDate);
        Button btnTime = findViewById(R.id.btnTime);
        TextView tvDateTime = findViewById(R.id.tvDateTime);

        btnDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                dateStr = String.format(Locale.getDefault(), "%02d/%02d/%04d", d, m + 1, y);
                tvDateTime.setText("Date: " + dateStr + "\nTime: " + timeStr);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnTime.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new TimePickerDialog(this, (view, h, min) -> {
                timeStr = String.format(Locale.getDefault(), "%02d:%02d", h, min);
                tvDateTime.setText("Date: " + dateStr + "\nTime: " + timeStr);
            }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show();
        });
    }
}
