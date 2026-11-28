package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UserDetailsActivity extends AppCompatActivity {
    private Button btnDisplayAllDetails;

    private EditText etUserFullName, etUserEmail, etUserPhone, etUserCity, etUserCourse;

    private TextView tvAllDetailsDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        etUserFullName = findViewById(R.id.etUserFullName);
        etUserEmail = findViewById(R.id.etUserEmail);
        etUserPhone = findViewById(R.id.etUserPhone);
        etUserCity = findViewById(R.id.etUserCity);
        etUserCourse = findViewById(R.id.etUserCourse);
        btnDisplayAllDetails = findViewById(R.id.btnDisplayAllDetails);
        tvAllDetailsDisplay = findViewById(R.id.tvAllDetailsDisplay);


        btnDisplayAllDetails.setOnClickListener(v -> {
            String name = etUserFullName.getText().toString().trim();
            String email = etUserEmail.getText().toString().trim();
            String phone = etUserPhone.getText().toString().trim();
            String city = etUserCity.getText().toString().trim();
            String course = etUserCourse.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || city.isEmpty() || course.isEmpty()) {
                Toast.makeText(this, "Please enter all user details", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder details = new StringBuilder();
            details.append("===== USER DETAILS =====\n\n");
            details.append("Name    : ").append(name).append("\n");
            details.append("Email   : ").append(email).append("\n");
            details.append("Phone   : ").append(phone).append("\n");
            details.append("City    : ").append(city).append("\n");
            details.append("Course  : ").append(course).append("\n");
            details.append("\n========================");

            tvAllDetailsDisplay.setText(details.toString());
            tvAllDetailsDisplay.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Details Displayed!", Toast.LENGTH_SHORT).show();
        });

    }
}

