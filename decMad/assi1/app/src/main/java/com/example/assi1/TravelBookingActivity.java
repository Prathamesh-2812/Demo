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

public class TravelBookingActivity extends AppCompatActivity {
    private Button btnBookTravel;

    private EditText etPassengerName, etDestination, etPassengerCount;
    private RadioGroup rgTravelClass;

    private TextView tvTravelResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_travel_booking);

        etPassengerName = findViewById(R.id.etPassengerName);
        etDestination = findViewById(R.id.etDestination);
        etPassengerCount = findViewById(R.id.etPassengerCount);
        rgTravelClass = findViewById(R.id.rgTravelClass);
        btnBookTravel = findViewById(R.id.btnBookTravel);
        tvTravelResult = findViewById(R.id.tvTravelResult);


        btnBookTravel.setOnClickListener(v -> {
            String name = etPassengerName.getText().toString().trim();
            String dest = etDestination.getText().toString().trim();
            String countStr = etPassengerCount.getText().toString().trim();

            if (name.isEmpty() || dest.isEmpty() || countStr.isEmpty()) {
                Toast.makeText(this, "Please fill in all details", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedClass = rgTravelClass.getCheckedRadioButtonId();
            if (checkedClass == -1) {
                Toast.makeText(this, "Please select travel class", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedClass);
            String travelClass = rb.getText().toString();

            try {
                int count = Integer.parseInt(countStr);
                if (count <= 0) {
                    Toast.makeText(this, "Passengers count must be >= 1", Toast.LENGTH_SHORT).show();
                    return;
                }

                StringBuilder sb = new StringBuilder();
                sb.append("=== Travel Booking Confirmed ===\n\n");
                sb.append("Primary Passenger : ").append(name).append("\n");
                sb.append("Destination       : ").append(dest).append("\n");
                sb.append("Travel Class      : ").append(travelClass).append("\n");
                sb.append("Total Passengers  : ").append(count);

                tvTravelResult.setText(sb.toString());
                tvTravelResult.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Travel Booking Confirmed!", Toast.LENGTH_SHORT).show();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number of passengers", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

