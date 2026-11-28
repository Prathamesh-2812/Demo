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
 * Practical 18: Payment Confirmation Dialog
 * Creates an application that displays a confirmation dialog showing payment amount
 * and provides Confirm and Cancel buttons.
 */
public class PaymentConfirmationActivity extends AppCompatActivity {

    private EditText etPaymentPayee, etPaymentAmount;
    private Button btnQuick500, btnQuick1500, btnQuick2500, btnProceedPayment;
    private TextView tvPaymentStatusSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_confirmation);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Payment Confirmation Dialog");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etPaymentPayee = findViewById(R.id.etPaymentPayee);
        etPaymentAmount = findViewById(R.id.etPaymentAmount);
        btnQuick500 = findViewById(R.id.btnQuick500);
        btnQuick1500 = findViewById(R.id.btnQuick1500);
        btnQuick2500 = findViewById(R.id.btnQuick2500);
        btnProceedPayment = findViewById(R.id.btnProceedPayment);
        tvPaymentStatusSummary = findViewById(R.id.tvPaymentStatusSummary);

        btnQuick500.setOnClickListener(v -> etPaymentAmount.setText("500"));
        btnQuick1500.setOnClickListener(v -> etPaymentAmount.setText("1500"));
        btnQuick2500.setOnClickListener(v -> etPaymentAmount.setText("2500"));

        btnProceedPayment.setOnClickListener(v -> showPaymentConfirmationDialog());
    }

    private void showPaymentConfirmationDialog() {
        String payee = etPaymentPayee.getText().toString().trim();
        String amountStr = etPaymentAmount.getText().toString().trim();

        if (payee.isEmpty()) {
            etPaymentPayee.setError("Enter payee name or purpose");
            return;
        }
        if (amountStr.isEmpty()) {
            etPaymentAmount.setError("Enter payment amount");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                etPaymentAmount.setError("Amount must be greater than 0");
                return;
            }
        } catch (NumberFormatException e) {
            etPaymentAmount.setError("Enter valid number");
            return;
        }

        // Confirmation Dialog displaying payment amount with Confirm and Cancel buttons
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Payment Confirmation");
        builder.setMessage("Are you sure you want to proceed with this payment?\n\n" +
                "• Payee: " + payee + "\n" +
                "• Amount: ₹" + String.format("%.2f", amount) + "\n" +
                "• Platform Fee: ₹0.00 (Free)\n" +
                "• Total Deducted: ₹" + String.format("%.2f", amount) + "\n\n" +
                "Select 'Confirm' to authorize payment or 'Cancel' to abort.");
        builder.setIcon(android.R.drawable.ic_dialog_info);

        builder.setPositiveButton("Confirm Payment", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String txnId = "UPI-TXN-" + System.currentTimeMillis();
                String receipt = "PAYMENT SUCCESSFUL!\n" +
                        "------------------------------------\n" +
                        "Transaction ID: " + txnId + "\n" +
                        "Amount Paid: ₹" + String.format("%.2f", amount) + "\n" +
                        "Paid to: " + payee + "\n" +
                        "Payment Status: Completed & Settled\n" +
                        "Payment Mode: Secure In-App UPI";

                tvPaymentStatusSummary.setText(receipt);
                Toast.makeText(PaymentConfirmationActivity.this, "Payment of ₹" + amountStr + " Successful!", Toast.LENGTH_LONG).show();
            }
        });

        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                tvPaymentStatusSummary.setText("Payment transaction was cancelled by the user. No money was deducted.");
                Toast.makeText(PaymentConfirmationActivity.this, "Payment Cancelled", Toast.LENGTH_SHORT).show();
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
