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

public class MobileRechargeActivity extends AppCompatActivity {
    private Button btnDoRecharge;

    private EditText etMobileNumber;
    private RadioGroup rgRechargePlan;

    private TextView tvRechargeResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mobile_recharge);

        etMobileNumber = findViewById(R.id.etMobileNumber);
        rgRechargePlan = findViewById(R.id.rgRechargePlan);
        btnDoRecharge = findViewById(R.id.btnDoRecharge);
        tvRechargeResult = findViewById(R.id.tvRechargeResult);


        btnDoRecharge.setOnClickListener(v -> {
            String mobile = etMobileNumber.getText().toString().trim();
            if (mobile.isEmpty()) {
                Toast.makeText(this, "Please enter mobile number", Toast.LENGTH_SHORT).show();
                return;
            }

            if (mobile.length() != 10) {
                Toast.makeText(this, "Please enter valid 10-digit mobile number", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedPlan = rgRechargePlan.getCheckedRadioButtonId();
            if (checkedPlan == -1) {
                Toast.makeText(this, "Please select a recharge plan", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(checkedPlan);
            String plan = rb.getText().toString();

            StringBuilder sb = new StringBuilder();
            sb.append("=== Recharge Successful! âš¡ ===\n\n");
            sb.append("Mobile Number : +91 ").append(mobile).append("\n");
            sb.append("Selected Plan : ").append(plan).append("\n");
            sb.append("Transaction ID: TXN").append(System.currentTimeMillis()).append("\n");
            sb.append("Status        : Active");

            tvRechargeResult.setText(sb.toString());
            tvRechargeResult.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Recharge Successful!", Toast.LENGTH_SHORT).show();
        });

    }
}

