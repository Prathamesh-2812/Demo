package com.example.assign4;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

/**
 * Practical 8: Hotel Room Booking Dialog
 * Creates a Custom Dialog to accept customer name, room type and booking date.
 * Displays the booking summary after confirmation.
 */
public class HotelBookingActivity extends AppCompatActivity {

    private Button btnOpenHotelBooking;
    private TextView tvHotelBookingSummary;

    private String dialogSelectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_booking);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Hotel Room Booking");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnOpenHotelBooking = findViewById(R.id.btnOpenHotelBooking);
        tvHotelBookingSummary = findViewById(R.id.tvHotelBookingSummary);

        btnOpenHotelBooking.setOnClickListener(v -> showCustomHotelBookingDialog());
    }

    private void showCustomHotelBookingDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_hotel_booking);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.92),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        EditText etCustomerName = dialog.findViewById(R.id.etCustomerName);
        RadioGroup rgRoomType = dialog.findViewById(R.id.rgRoomType);
        Button btnPickBookingDate = dialog.findViewById(R.id.btnPickBookingDate);
        TextView tvSelectedBookingDate = dialog.findViewById(R.id.tvSelectedBookingDate);
        Button btnHotelCancel = dialog.findViewById(R.id.btnHotelCancel);
        Button btnHotelConfirm = dialog.findViewById(R.id.btnHotelConfirm);

        dialogSelectedDate = "";

        btnPickBookingDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(
                    this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        dialogSelectedDate = String.format(Locale.getDefault(), "%02d/%02d/%d", selectedDay, selectedMonth + 1, selectedYear);
                        tvSelectedBookingDate.setText(dialogSelectedDate);
                    },
                    year, month, day
            );
            datePicker.show();
        });

        btnHotelCancel.setOnClickListener(v -> dialog.dismiss());

        btnHotelConfirm.setOnClickListener(v -> {
            String customerName = etCustomerName.getText().toString().trim();
            if (customerName.isEmpty()) {
                etCustomerName.setError("Please enter customer name");
                return;
            }
            if (dialogSelectedDate.isEmpty()) {
                Toast.makeText(HotelBookingActivity.this, "Please select check-in date", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedRadioId = rgRoomType.getCheckedRadioButtonId();
            RadioButton selectedRadio = dialog.findViewById(checkedRadioId);
            String roomType = (selectedRadio != null) ? selectedRadio.getText().toString() : "Standard Room";

            String bookingSummary = "HOTEL RESERVATION CONFIRMED\n" +
                    "------------------------------------\n" +
                    "Booking ID: HTL-" + (int)(Math.random() * 90000 + 10000) + "\n" +
                    "Customer Name: " + customerName + "\n" +
                    "Room Category: " + roomType + "\n" +
                    "Check-in Date: " + dialogSelectedDate + "\n" +
                    "Status: Room Blocked & Confirmed\n" +
                    "Payment Mode: Pay at Hotel Front Desk";

            tvHotelBookingSummary.setText(bookingSummary);
            dialog.dismiss();
            Toast.makeText(HotelBookingActivity.this, "Room Booked Successfully!", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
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
