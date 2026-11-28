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

public class BankRegistrationActivity extends AppCompatActivity {
    private Button btnRegisterBank;

    private EditText etAccountHolder, etAccountNumber, etInitialDeposit;
    private RadioGroup rgAccountType;

    private TextView tvBankResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bank_registration);

        etAccountHolder = findViewById(R.id.etAccountHolder);
        etAccountNumber = findViewById(R.id.etAccountNumber);
        etInitialDeposit = findViewById(R.id.etInitialDeposit);
        rgAccountType = findViewById(R.id.rgAccountType);
        btnRegisterBank = findViewById(R.id.btnRegisterBank);
        tvBankResult = findViewById(R.id.tvBankResult);


        btnRegisterBank.setOnClickListener(v -> {
            String name = etAccountHolder.getText().toString().trim();
            String accNo = etAccountNumber.getText().toString().trim();
            String deposit = etInitialDeposit.getText().toString().trim();

            if (name.isEmpty() || accNo.isEmpty() || deposit.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedType = rgAccountType.getCheckedRadioButtonId();
            if (checkedType == -1) {
                Toast.makeText(this, "Please select Account Type", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedType);
            String type = rb.getText().toString();

            StringBuilder sb = new StringBuilder();
            sb.append("=== Bank Account Created ===\n\n");
            sb.append("Account Holder : ").append(name).append("\n");
            sb.append("Account Number : ").append(accNo).append("\n");
            sb.append("Account Type   : ").append(type).append("\n");
            sb.append("Initial Deposit: â‚¹").append(deposit);

            tvBankResult.setText(sb.toString());
            tvBankResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Account Registered!", Toast.LENGTH_SHORT).show();
        });

    }
}

