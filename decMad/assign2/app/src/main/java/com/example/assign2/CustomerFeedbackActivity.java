package com.example.assign2;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class CustomerFeedbackActivity extends AppCompatActivity {

    private EditText etCustomerName, etFeedbackMessage;
    private Button btnSubmitFeedback;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_feedback);

        rootLayout = findViewById(R.id.rootLayout);
        etCustomerName = findViewById(R.id.etCustomerName);
        etFeedbackMessage = findViewById(R.id.etFeedbackMessage);
        btnSubmitFeedback = findViewById(R.id.btnSubmitFeedback);

        btnSubmitFeedback.setOnClickListener(v -> {
            String name = etCustomerName.getText().toString().trim();
            String feedback = etFeedbackMessage.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                Toast.makeText(this, "Please enter your name!", Toast.LENGTH_SHORT).show();
                etCustomerName.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(feedback)) {
                Toast.makeText(this, "Please write some feedback!", Toast.LENGTH_SHORT).show();
                etFeedbackMessage.requestFocus();
                return;
            }

            etCustomerName.setText("");
            etFeedbackMessage.setText("");

            Snackbar.make(rootLayout, "Feedback submitted by " + name + "! Thank you 👍", Snackbar.LENGTH_LONG)
                    .setAction("DISMISS", view -> {})
                    .show();
        });
    }
}
