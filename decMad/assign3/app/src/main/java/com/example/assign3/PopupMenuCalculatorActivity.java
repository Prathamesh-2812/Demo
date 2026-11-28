package com.example.assign3;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class PopupMenuCalculatorActivity extends AppCompatActivity {

    private EditText etNum1;
    private EditText etNum2;
    private Button btnCalculatePopup;
    private TextView tvCalcResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_popup_menu_calculator);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("PopupMenu Calculator");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        btnCalculatePopup = findViewById(R.id.btnCalculatePopup);
        tvCalcResult = findViewById(R.id.tvCalcResult);

        btnCalculatePopup.setOnClickListener(v -> showCalculatorPopup());
    }

    private void showCalculatorPopup() {
        PopupMenu popup = new PopupMenu(this, btnCalculatePopup);
        popup.getMenuInflater().inflate(R.menu.menu_pract5, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            String s1 = etNum1.getText().toString().trim();
            String s2 = etNum2.getText().toString().trim();

            if (s1.isEmpty() || s2.isEmpty()) {
                Toast.makeText(this, "Please enter both numbers first!", Toast.LENGTH_SHORT).show();
                return true;
            }

            double num1 = Double.parseDouble(s1);
            double num2 = Double.parseDouble(s2);
            double result = 0;
            String opSymbol = "";

            int id = item.getItemId();
            if (id == R.id.op_add) {
                result = num1 + num2;
                opSymbol = "+";
            } else if (id == R.id.op_sub) {
                result = num1 - num2;
                opSymbol = "-";
            } else if (id == R.id.op_mul) {
                result = num1 * num2;
                opSymbol = "×";
            } else if (id == R.id.op_div) {
                if (num2 == 0) {
                    Toast.makeText(this, "Cannot divide by zero!", Toast.LENGTH_SHORT).show();
                    tvCalcResult.setText("Result: Error (Division by Zero)");
                    return true;
                }
                result = num1 / num2;
                opSymbol = "÷";
            }

            tvCalcResult.setText("Result: " + num1 + " " + opSymbol + " " + num2 + " = " + result);
            Toast.makeText(this, "Calculated: " + item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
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
