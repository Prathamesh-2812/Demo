package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MovieBookingActivity extends AppCompatActivity {
    private Button btnBookTickets;

    private EditText etCustomerName, etMovieName, etTicketCount;
    private RadioGroup rgSeatType;

    private TextView tvBookingResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_booking);

        etCustomerName = findViewById(R.id.etCustomerName);
        etMovieName = findViewById(R.id.etMovieName);
        etTicketCount = findViewById(R.id.etTicketCount);
        rgSeatType = findViewById(R.id.rgSeatType);
        btnBookTickets = findViewById(R.id.btnBookTickets);
        tvBookingResult = findViewById(R.id.tvBookingResult);


        btnBookTickets.setOnClickListener(v -> {
            String custName = etCustomerName.getText().toString().trim();
            String movie = etMovieName.getText().toString().trim();
            String countStr = etTicketCount.getText().toString().trim();

            if (custName.isEmpty() || movie.isEmpty() || countStr.isEmpty()) {
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedSeat = rgSeatType.getCheckedRadioButtonId();
            if (checkedSeat == -1) {
                Toast.makeText(this, "Please select seat type", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int count = Integer.parseInt(countStr);
                if (count <= 0) {
                    Toast.makeText(this, "Number of tickets must be at least 1", Toast.LENGTH_SHORT).show();
                    return;
                }

                int pricePerTicket = 0;
                String seatName = "";

                if (checkedSeat == R.id.rbSeatSilver) {
                    pricePerTicket = 150;
                    seatName = "Silver (â‚¹150)";
                } else if (checkedSeat == R.id.rbSeatGold) {
                    pricePerTicket = 250;
                    seatName = "Gold (â‚¹250)";
                } else if (checkedSeat == R.id.rbSeatPlatinum) {
                    pricePerTicket = 350;
                    seatName = "Platinum (â‚¹350)";
                }

                int totalPrice = count * pricePerTicket;

                StringBuilder sb = new StringBuilder();
                sb.append("=== Movie Booking Confirmed ===\n\n");
                sb.append("Customer Name     : ").append(custName).append("\n");
                sb.append("Movie Name        : ").append(movie).append("\n");
                sb.append("Seat Type         : ").append(seatName).append("\n");
                sb.append("Number of Tickets : ").append(count).append("\n\n");
                sb.append("Total Price       : â‚¹").append(totalPrice);

                tvBookingResult.setText(sb.toString());
                tvBookingResult.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Tickets Booked!", Toast.LENGTH_SHORT).show();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid ticket count", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

