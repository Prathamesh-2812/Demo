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
 * Practical 2: Appointment Booking System
 * Creates an application using DatePickerDialog and TimePickerDialog
 * to select appointment date and time. Displays complete appointment details in TextView.
 */
public class AppointmentBookingActivity extends AppCompatActivity {

    private EditText etPatientName;
    private Spinner spDoctor;
    private Button btnSelectDate, btnSelectTime, btnBookAppointment;
    private TextView tvSelectedDate, tvSelectedTime, tvAppointmentDetails;

    private String selectedDate = "";
    private String selectedTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment_booking);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Appointment Booking");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etPatientName = findViewById(R.id.etPatientName);
        spDoctor = findViewById(R.id.spDoctor);
        btnSelectDate = findViewById(R.id.btnSelectDate);
        btnSelectTime = findViewById(R.id.btnSelectTime);
        btnBookAppointment = findViewById(R.id.btnBookAppointment);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        tvSelectedTime = findViewById(R.id.tvSelectedTime);
        tvAppointmentDetails = findViewById(R.id.tvAppointmentDetails);

        String[] doctors = {
                "Dr. Amit Sharma - Cardiologist",
                "Dr. Neha Patil - General Physician",
                "Dr. Rajesh Deshmukh - Orthopedic",
                "Dr. Priya Kulkarni - Dermatologist"
        };
        ArrayAdapter<String> doctorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, doctors);
        spDoctor.setAdapter(doctorAdapter);

        // DatePickerDialog
        btnSelectDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    AppointmentBookingActivity.this,
                    (view, year1, monthOfYear, dayOfMonth) -> {
                        selectedDate = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, monthOfYear + 1, year1);
                        tvSelectedDate.setText(selectedDate);
                    },
                    year, month, day
            );
            datePickerDialog.show();
        });

        // TimePickerDialog
        btnSelectTime.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    AppointmentBookingActivity.this,
                    (view, hourOfDay, minuteOfHour) -> {
                        String amPm = (hourOfDay >= 12) ? "PM" : "AM";
                        int displayHour = (hourOfDay > 12) ? hourOfDay - 12 : (hourOfDay == 0 ? 12 : hourOfDay);
                        selectedTime = String.format(Locale.getDefault(), "%02d:%02d %s", displayHour, minuteOfHour, amPm);
                        tvSelectedTime.setText(selectedTime);
                    },
                    hour, minute, false
            );
            timePickerDialog.show();
        });

        // Confirm appointment
        btnBookAppointment.setOnClickListener(v -> {
            String patientName = etPatientName.getText().toString().trim();
            if (patientName.isEmpty()) {
                etPatientName.setError("Enter patient name");
                return;
            }
            if (selectedDate.isEmpty()) {
                Toast.makeText(this, "Please select an appointment date", Toast.LENGTH_SHORT).show();
                return;
            }
            if (selectedTime.isEmpty()) {
                Toast.makeText(this, "Please select an appointment time", Toast.LENGTH_SHORT).show();
                return;
            }

            String doctor = spDoctor.getSelectedItem().toString();
            String receipt = "APPOINTMENT CONFIRMED\n" +
                    "------------------------------------\n" +
                    "Token No: " + (int)(Math.random() * 900 + 100) + "\n" +
                    "Patient Name: " + patientName + "\n" +
                    "Doctor: " + doctor + "\n" +
                    "Date: " + selectedDate + "\n" +
                    "Time: " + selectedTime + "\n" +
                    "Status: Confirmed & Scheduled\n" +
                    "Venue: Medical OPD Room 3";

            tvAppointmentDetails.setText(receipt);
            Toast.makeText(this, "Appointment Booked Successfully!", Toast.LENGTH_SHORT).show();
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
