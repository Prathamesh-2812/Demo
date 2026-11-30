package com.example.myapplication;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.Locale;

public class DateFormatDDMMYYYYActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Date DD/MM/YYYY");
        setContentView(R.layout.activity_date_format_ddmmyyyy);

        Button btnAction = findViewById(R.id.btnAction);
        TextView tvResult = findViewById(R.id.tvResult);

        btnAction.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                String formatted = String.format(Locale.getDefault(), "%02d/%02d/%04d", d, m + 1, y);
                tvResult.setText("Date: " + formatted);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });
    }
}
