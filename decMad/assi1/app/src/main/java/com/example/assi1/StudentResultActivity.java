package com.example.assi1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class StudentResultActivity extends AppCompatActivity {
    private Button btnCalcResult;

    private EditText etSub1, etSub2, etSub3, etSub4, etSub5;

    private TextView tvStudentResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_result);

        etSub1 = findViewById(R.id.etSub1);
        etSub2 = findViewById(R.id.etSub2);
        etSub3 = findViewById(R.id.etSub3);
        etSub4 = findViewById(R.id.etSub4);
        etSub5 = findViewById(R.id.etSub5);
        btnCalcResult = findViewById(R.id.btnCalcResult);
        tvStudentResult = findViewById(R.id.tvStudentResult);


        btnCalcResult.setOnClickListener(v -> {
            String s1 = etSub1.getText().toString().trim();
            String s2 = etSub2.getText().toString().trim();
            String s3 = etSub3.getText().toString().trim();
            String s4 = etSub4.getText().toString().trim();
            String s5 = etSub5.getText().toString().trim();

            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty()) {
                Toast.makeText(this, "Please enter marks for all 5 subjects", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double m1 = Double.parseDouble(s1);
                double m2 = Double.parseDouble(s2);
                double m3 = Double.parseDouble(s3);
                double m4 = Double.parseDouble(s4);
                double m5 = Double.parseDouble(s5);

                if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100 || m4 < 0 || m4 > 100 || m5 < 0 || m5 > 100) {
                    Toast.makeText(this, "Marks must be between 0 and 100", Toast.LENGTH_SHORT).show();
                    return;
                }

                double total = m1 + m2 + m3 + m4 + m5;
                double percentage = total / 5.0;
                String grade;

                if (m1 < 35 || m2 < 35 || m3 < 35 || m4 < 35 || m5 < 35) {
                    grade = "Fail (Passed in all required)";
                } else if (percentage >= 75) {
                    grade = "Distinction (A+)";
                } else if (percentage >= 60) {
                    grade = "First Class (A)";
                } else if (percentage >= 50) {
                    grade = "Second Class (B)";
                } else {
                    grade = "Pass Class (C)";
                }

                StringBuilder sb = new StringBuilder();
                sb.append("=== Student Result ===\n\n");
                sb.append(String.format(Locale.getDefault(), "Total Marks : %.0f / 500\n", total));
                sb.append(String.format(Locale.getDefault(), "Percentage  : %.2f %%\n", percentage));
                sb.append("Grade       : ").append(grade);

                tvStudentResult.setText(sb.toString());
                tvStudentResult.setVisibility(View.VISIBLE);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid marks entered", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

