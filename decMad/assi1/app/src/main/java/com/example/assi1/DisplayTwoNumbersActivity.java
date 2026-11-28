package com.example.assi1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayTwoNumbersActivity extends AppCompatActivity {
    private Button btnDisplayNums;

    private EditText etFirstNum, etSecondNum;

    private TextView tvDisplayNumsResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_two_numbers);

        etFirstNum = findViewById(R.id.etFirstNum);
        etSecondNum = findViewById(R.id.etSecondNum);
        btnDisplayNums = findViewById(R.id.btnDisplayNums);
        tvDisplayNumsResult = findViewById(R.id.tvDisplayNumsResult);


        btnDisplayNums.setOnClickListener(v -> {
            String n1 = etFirstNum.getText().toString().trim();
            String n2 = etSecondNum.getText().toString().trim();

            if (n1.isEmpty() || n2.isEmpty()) {
                Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            tvDisplayNumsResult.setText("First Number = " + n1 + "\nSecond Number = " + n2);
        });

    }
}

