package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ClearFieldsActivity extends AppCompatActivity {
    private Button btnSubmitFields, btnClearAll;

    private EditText etClearName, etClearEmail, etClearPhone, etClearCity;

    private TextView tvClearStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clear_fields);

        etClearName = findViewById(R.id.etClearName);
        etClearEmail = findViewById(R.id.etClearEmail);
        etClearPhone = findViewById(R.id.etClearPhone);
        etClearCity = findViewById(R.id.etClearCity);
        btnSubmitFields = findViewById(R.id.btnSubmitFields);
        btnClearAll = findViewById(R.id.btnClearAll);
        tvClearStatus = findViewById(R.id.tvClearStatus);


        btnSubmitFields.setOnClickListener(v -> {
            String name = etClearName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please fill in fields", Toast.LENGTH_SHORT).show();
            } else {
                tvClearStatus.setText("Details submitted for: " + name);
                Toast.makeText(this, "Submitted!", Toast.LENGTH_SHORT).show();
            }
        });

        btnClearAll.setOnClickListener(v -> {
            etClearName.setText("");
            etClearEmail.setText("");
            etClearPhone.setText("");
            etClearCity.setText("");
            tvClearStatus.setText("All fields cleared successfully!");
            Toast.makeText(this, "All fields cleared!", Toast.LENGTH_SHORT).show();
        });

    }
}

