package com.example.assign4;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 3: Event Registration Dialog
 * Creates a Custom Dialog containing Name, Email and Mobile Number fields.
 * On submission, displays the entered details in the main Activity.
 */
public class EventRegistrationActivity extends AppCompatActivity {

    private Button btnOpenEventDialog;
    private TextView tvEventRegisteredDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_registration);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Event Registration");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnOpenEventDialog = findViewById(R.id.btnOpenEventDialog);
        tvEventRegisteredDetails = findViewById(R.id.tvEventRegisteredDetails);

        btnOpenEventDialog.setOnClickListener(v -> showCustomRegistrationDialog());
    }

    private void showCustomRegistrationDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_event_registration);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.90),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        EditText etDialogName = dialog.findViewById(R.id.etDialogName);
        EditText etDialogEmail = dialog.findViewById(R.id.etDialogEmail);
        EditText etDialogMobile = dialog.findViewById(R.id.etDialogMobile);
        Button btnDialogCancel = dialog.findViewById(R.id.btnDialogCancel);
        Button btnDialogSubmit = dialog.findViewById(R.id.btnDialogSubmit);

        btnDialogCancel.setOnClickListener(v -> dialog.dismiss());

        btnDialogSubmit.setOnClickListener(v -> {
            String name = etDialogName.getText().toString().trim();
            String email = etDialogEmail.getText().toString().trim();
            String mobile = etDialogMobile.getText().toString().trim();

            if (name.isEmpty()) {
                etDialogName.setError("Enter full name");
                return;
            }
            if (email.isEmpty()) {
                etDialogEmail.setError("Enter email address");
                return;
            }
            if (mobile.isEmpty() || mobile.length() < 10) {
                etDialogMobile.setError("Enter valid 10-digit mobile number");
                return;
            }

            // Display in main activity
            String details = "EVENT ATTENDEE REGISTERED\n" +
                    "------------------------------------\n" +
                    "Registration ID: REG-" + System.currentTimeMillis() % 100000 + "\n" +
                    "Full Name: " + name + "\n" +
                    "Email Address: " + email + "\n" +
                    "Mobile Number: " + mobile + "\n" +
                    "Status: Registered for Tech Symposium 2026";

            tvEventRegisteredDetails.setText(details);
            dialog.dismiss();
            Toast.makeText(EventRegistrationActivity.this, "Registered successfully!", Toast.LENGTH_SHORT).show();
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
