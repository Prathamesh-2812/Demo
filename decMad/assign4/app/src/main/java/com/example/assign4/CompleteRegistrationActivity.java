package com.example.assign4;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Practical 20: Complete Registration and Confirmation System
 * Creates an application with a registration form, Custom Dialog confirmation
 * and ProgressBar loading screen. Displays successful registration after completion.
 */
public class CompleteRegistrationActivity extends AppCompatActivity {

    private LinearLayout cardCompleteRegForm, layoutSubmissionLoading, cardCompleteSuccess;
    private EditText etCompName, etCompPRN, etCompEmail, etCompPhone;
    private Spinner spCompBranch;
    private Button btnSubmitCompleteReg, btnResetCompleteForm;
    private TextView tvFinalRegistrationSummary;

    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complete_registration);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Complete Registration System");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        cardCompleteRegForm = findViewById(R.id.cardCompleteRegForm);
        layoutSubmissionLoading = findViewById(R.id.layoutSubmissionLoading);
        cardCompleteSuccess = findViewById(R.id.cardCompleteSuccess);

        etCompName = findViewById(R.id.etCompName);
        etCompPRN = findViewById(R.id.etCompPRN);
        etCompEmail = findViewById(R.id.etCompEmail);
        etCompPhone = findViewById(R.id.etCompPhone);
        spCompBranch = findViewById(R.id.spCompBranch);

        btnSubmitCompleteReg = findViewById(R.id.btnSubmitCompleteReg);
        btnResetCompleteForm = findViewById(R.id.btnResetCompleteForm);
        tvFinalRegistrationSummary = findViewById(R.id.tvFinalRegistrationSummary);

        String[] branches = {
                "Computer Engineering",
                "Artificial Intelligence & Machine Learning",
                "Information Technology",
                "Electronics & Telecommunication",
                "Mechanical Engineering"
        };
        ArrayAdapter<String> branchAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, branches);
        spCompBranch.setAdapter(branchAdapter);

        btnSubmitCompleteReg.setOnClickListener(v -> validateAndShowConfirmCustomDialog());

        btnResetCompleteForm.setOnClickListener(v -> {
            cardCompleteSuccess.setVisibility(View.GONE);
            layoutSubmissionLoading.setVisibility(View.GONE);
            cardCompleteRegForm.setVisibility(View.VISIBLE);

            etCompName.setText("");
            etCompPRN.setText("");
            etCompEmail.setText("");
            etCompPhone.setText("");
            etCompName.requestFocus();
            Toast.makeText(this, "Form reset for next student", Toast.LENGTH_SHORT).show();
        });
    }

    private void validateAndShowConfirmCustomDialog() {
        String name = etCompName.getText().toString().trim();
        String prn = etCompPRN.getText().toString().trim();
        String branch = spCompBranch.getSelectedItem().toString();
        String email = etCompEmail.getText().toString().trim();
        String phone = etCompPhone.getText().toString().trim();

        if (name.isEmpty()) {
            etCompName.setError("Enter candidate name");
            return;
        }
        if (prn.isEmpty()) {
            etCompPRN.setError("Enter PRN / Roll number");
            return;
        }
        if (email.isEmpty()) {
            etCompEmail.setError("Enter email address");
            return;
        }
        if (phone.isEmpty() || phone.length() < 10) {
            etCompPhone.setError("Enter valid 10-digit mobile");
            return;
        }

        // Step 1: Open Custom Dialog for Confirmation
        Dialog confirmDialog = new Dialog(this);
        confirmDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        confirmDialog.setContentView(R.layout.dialog_confirm_registration);

        if (confirmDialog.getWindow() != null) {
            confirmDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            confirmDialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.92),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        TextView tvSummary = confirmDialog.findViewById(R.id.tvConfirmDetailsSummary);
        Button btnEdit = confirmDialog.findViewById(R.id.btnCancelConfirmation);
        Button btnConfirm = confirmDialog.findViewById(R.id.btnProceedConfirmation);

        String summaryText = "• Full Name: " + name + "\n" +
                "• PRN: " + prn + "\n" +
                "• Branch: " + branch + "\n" +
                "• Email: " + email + "\n" +
                "• Phone: " + phone;
        tvSummary.setText(summaryText);

        btnEdit.setOnClickListener(v -> confirmDialog.dismiss());

        btnConfirm.setOnClickListener(v -> {
            confirmDialog.dismiss();

            // Step 2: Show ProgressBar Loading Screen
            cardCompleteRegForm.setVisibility(View.GONE);
            cardCompleteSuccess.setVisibility(View.GONE);
            layoutSubmissionLoading.setVisibility(View.VISIBLE);

            // Step 3: Simulate server processing with thread & handler
            new Thread(() -> {
                try {
                    Thread.sleep(2200); // 2.2 seconds simulation
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                handler.post(() -> {
                    // Step 4: Hide loading and display Successful Registration
                    layoutSubmissionLoading.setVisibility(View.GONE);
                    cardCompleteSuccess.setVisibility(View.VISIBLE);

                    String regId = "REG-MSBTE-" + (int)(Math.random() * 900000 + 100000);
                    String finalSummary = "STUDENT ENROLLMENT CERTIFICATE\n" +
                            "------------------------------------\n" +
                            "Registration ID: " + regId + "\n" +
                            "Candidate Name : " + name + "\n" +
                            "PRN Number     : " + prn + "\n" +
                            "Department     : " + branch + "\n" +
                            "Email Address  : " + email + "\n" +
                            "Contact Number : " + phone + "\n" +
                            "Submission Date: " + new java.util.Date().toString() + "\n" +
                            "Approval Status: Verified & Confirmed in Central Database";

                    tvFinalRegistrationSummary.setText(finalSummary);
                    Toast.makeText(CompleteRegistrationActivity.this, "Registration Completed Successfully!", Toast.LENGTH_LONG).show();
                });
            }).start();
        });

        confirmDialog.show();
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
