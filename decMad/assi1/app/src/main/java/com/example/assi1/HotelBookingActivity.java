package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class HotelBookingActivity extends AppCompatActivity {
    private Button btnBookHotel;

    private EditText etHotelCustName, etHotelContact, etHotelDays;
    private RadioGroup rgRoomType;
    private CheckBox cbFacilityBreakfast, cbFacilityWifi, cbFacilityPool;

    private TextView tvHotelResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_booking);

        etHotelCustName = findViewById(R.id.etHotelCustName);
        etHotelContact = findViewById(R.id.etHotelContact);
        etHotelDays = findViewById(R.id.etHotelDays);
        rgRoomType = findViewById(R.id.rgRoomType);
        cbFacilityBreakfast = findViewById(R.id.cbFacilityBreakfast);
        cbFacilityWifi = findViewById(R.id.cbFacilityWifi);
        cbFacilityPool = findViewById(R.id.cbFacilityPool);
        btnBookHotel = findViewById(R.id.btnBookHotel);
        tvHotelResult = findViewById(R.id.tvHotelResult);


        btnBookHotel.setOnClickListener(v -> {
            String name = etHotelCustName.getText().toString().trim();
            String contact = etHotelContact.getText().toString().trim();
            String daysStr = etHotelDays.getText().toString().trim();

            if (name.isEmpty() || contact.isEmpty() || daysStr.isEmpty()) {
                Toast.makeText(this, "Please enter all customer details", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedRoom = rgRoomType.getCheckedRadioButtonId();
            if (checkedRoom == -1) {
                Toast.makeText(this, "Please select room type", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int days = Integer.parseInt(daysStr);
                if (days <= 0) {
                    Toast.makeText(this, "Number of days must be at least 1", Toast.LENGTH_SHORT).show();
                    return;
                }

                int roomRatePerDay = 0;
                String roomTypeName = "";

                if (checkedRoom == R.id.rbRoomStandard) {
                    roomRatePerDay = 1500;
                    roomTypeName = "Standard Room (â‚¹1,500/day)";
                } else if (checkedRoom == R.id.rbRoomDeluxe) {
                    roomRatePerDay = 2500;
                    roomTypeName = "Deluxe Room (â‚¹2,500/day)";
                } else if (checkedRoom == R.id.rbRoomSuite) {
                    roomRatePerDay = 4000;
                    roomTypeName = "Luxury Suite (â‚¹4,000/day)";
                }

                int facilityCostPerDay = 0;
                ArrayList<String> facilities = new ArrayList<>();
                if (cbFacilityBreakfast.isChecked()) {
                    facilities.add("Complimentary Breakfast (â‚¹200/day)");
                    facilityCostPerDay += 200;
                }
                if (cbFacilityWifi.isChecked()) {
                    facilities.add("High-Speed Wi-Fi (â‚¹100/day)");
                    facilityCostPerDay += 100;
                }
                if (cbFacilityPool.isChecked()) {
                    facilities.add("Swimming Pool Access (â‚¹300/day)");
                    facilityCostPerDay += 300;
                }

                int totalPerDay = roomRatePerDay + facilityCostPerDay;
                int grandTotal = totalPerDay * days;

                StringBuilder sb = new StringBuilder();
                sb.append("=== Hotel Booking Confirmation ===\n\n");
                sb.append("Customer Name : ").append(name).append("\n");
                sb.append("Contact       : ").append(contact).append("\n");
                sb.append("Room Type     : ").append(roomTypeName).append("\n");
                sb.append("Duration      : ").append(days).append(" Days\n");
                sb.append("Facilities    :\n");
                if (facilities.isEmpty()) {
                    sb.append("â€¢ Standard Amenities Only\n");
                } else {
                    for (String f : facilities) {
                        sb.append("â€¢ ").append(f).append("\n");
                    }
                }
                sb.append("\nTotal Bill Amount: â‚¹").append(grandTotal);

                tvHotelResult.setText(sb.toString());
                tvHotelResult.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Hotel Room Booked!", Toast.LENGTH_SHORT).show();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number of days", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

