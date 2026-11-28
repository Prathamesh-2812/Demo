package com.example.assi1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ExamEligibilityActivity extends AppCompatActivity {
    private Button btnCheckEligibility;

    private EditText etAttendance, etInternalMarks;

    private TextView tvEligibilityResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_eligibility);

        etAttendance = findViewById(R.id.etAttendance);
        etInternalMarks = findViewById(R.id.etInternalMarks);
        btnCheckEligibility = findViewById(R.id.btnCheckEligibility);
        tvEligibilityResult = findViewById(R.id.tvEligibilityResult);


        btnCheckEligibility.setOnClickListener(v -> {
            String attStr = etAttendance.getText().toString().trim();
            String marksStr = etInternalMarks.getText().toString().trim();

            if (attStr.isEmpty() || marksStr.isEmpty()) {
                Toast.makeText(this, "Please enter Attendance and Marks", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double attendance = Double.parseDouble(attStr);
                double marks = Double.parseDouble(marksStr);

                if (attendance < 0 || attendance > 100 || marks < 0 || marks > 100) {
                    Toast.makeText(this, "Values must be between 0 and 100", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Eligibility condition: Attendance >= 75% AND Internal Marks >= 40
                boolean isEligible = (attendance >= 75.0) && (marks >= 40.0);

                StringBuilder sb = new StringBuilder();
                sb.append("=== Exam Eligibility Status ===\n\n");
                sb.append("Attendance     : ").append(attendance).append("% (Min required: 75%)\n");
                sb.append("Internal Marks : ").append(marks).append(" (Min required: 40)\n\n");

                if (isEligible) {
                    sb.append("Result: ELIGIBLE FOR SEMESTER EXAMS! ðŸŽ‰");
                    tvEligibilityResult.setTextColor(Color.parseColor("#2E7D32"));
                    tvEligibilityResult.setBackgroundColor(Color.parseColor("#E8F5E9"));
                } else {
                    sb.append("Result: NOT ELIGIBLE âŒ\nReason: ");
                    if (attendance < 75.0 && marks < 40.0) {
                        sb.append("Low attendance & low internal marks.");
                    } else if (attendance < 75.0) {
                        sb.append("Attendance is below 75%.");
                    } else {
                        sb.append("Internal marks are below 40.");
                    }
                    tvEligibilityResult.setTextColor(Color.parseColor("#C62828"));
                    tvEligibilityResult.setBackgroundColor(Color.parseColor("#FFEBEE"));
                }

                tvEligibilityResult.setText(sb.toString());
                tvEligibilityResult.setVisibility(View.VISIBLE);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number entered", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

