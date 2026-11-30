package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class UserDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("User Details");
        setContentView(R.layout.activity_user_details);

        EditText etName = findViewById(R.id.etName);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPhone = findViewById(R.id.etPhone);
        EditText etAge = findViewById(R.id.etAge);
        Button btnShow = findViewById(R.id.btnShow);
        TextView tvDetails = findViewById(R.id.tvDetails);

        btnShow.setOnClickListener(v -> {
            String details = "Name: " + etName.getText().toString().trim()
                    + "\nEmail: " + etEmail.getText().toString().trim()
                    + "\nPhone: " + etPhone.getText().toString().trim()
                    + "\nAge: " + etAge.getText().toString().trim();
            tvDetails.setText(details);
        });
    }
}
