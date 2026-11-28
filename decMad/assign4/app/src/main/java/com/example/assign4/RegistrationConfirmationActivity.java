package com.example.assign4;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 12: Registration Confirmation Dialog
 * Creates an application that displays a confirmation AlertDialog after entering student registration details.
 */
public class RegistrationConfirmationActivity extends AppCompatActivity {

    private EditText etRegStudentName, etRegCourse, etRegEmail, etRegPhone;
    private Button btnSubmitReg;
    private TextView tvRegConfirmationStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_confirmation);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Registration Confirmation");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etRegStudentName = findViewById(R.id.etRegStudentName);
        etRegCourse = findViewById(R.id.etRegCourse);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPhone = findViewById(R.id.etRegPhone);
        btnSubmitReg = findViewById(R.id.btnSubmitReg);
        tvRegConfirmationStatus = findViewById(R.id.tvRegConfirmationStatus);

        btnSubmitReg.setOnClickListener(v -> validateAndShowConfirmDialog());
    }

    private void validateAndShowConfirmDialog() {
        String name = etRegStudentName.getText().toString().trim();
        String course = etRegCourse.getText().toString().trim();
        String email = etRegEmail.getText().toString().trim();
        String phone = etRegPhone.getText().toString().trim();

        if (name.isEmpty()) {
            etRegStudentName.setError("Enter student name");
            return;
        }
        if (course.isEmpty()) {
            etRegCourse.setError("Enter course");
            return;
        }
        if (email.isEmpty()) {
            etRegEmail.setError("Enter email address");
            return;
        }
        if (phone.isEmpty() || phone.length() < 10) {
            etRegPhone.setError("Enter valid 10-digit mobile");
            return;
        }

        // Show AlertDialog Confirmation
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirm Registration Details");
        builder.setMessage("Please review and confirm your admission details:\n\n" +
                "• Student Name: " + name + "\n" +
                "• Course / Program: " + course + "\n" +
                "• Email Address: " + email + "\n" +
                "• Contact Number: " + phone + "\n\n" +
                "Do you want to confirm and submit this registration?");
        builder.setIcon(android.R.drawable.ic_dialog_info);

        builder.setPositiveButton("Confirm & Submit", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String confirmationSummary = "REGISTRATION CONFIRMED!\n" +
                        "------------------------------------\n" +
                        "Application No: APP-2026-" + (int)(Math.random() * 9000 + 1000) + "\n" +
                        "Candidate Name: " + name + "\n" +
                        "Enrolled Program: " + course + "\n" +
                        "Email: " + email + "\n" +
                        "Mobile: " + phone + "\n" +
                        "Submission Status: Verified and Confirmed via AlertDialog";

                tvRegConfirmationStatus.setText(confirmationSummary);
                Toast.makeText(RegistrationConfirmationActivity.this, "Registration Confirmed Successfully!", Toast.LENGTH_LONG).show();
            }
        });

        builder.setNegativeButton("Edit Details", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                tvRegConfirmationStatus.setText("User selected 'Edit Details'. Modify fields above and re-submit.");
                Toast.makeText(RegistrationConfirmationActivity.this, "You may modify your details.", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setCancelable(false);
        builder.show();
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
