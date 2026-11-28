package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class OnlineExamResultActivity extends AppCompatActivity {

    private RadioGroup rgExamQ1, rgExamQ2, rgExamQ3;
    private Button btnSubmitExam, btnResetExam;
    private View rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online_exam_result);

        rootLayout = findViewById(R.id.rootLayout);
        rgExamQ1 = findViewById(R.id.rgExamQ1);
        rgExamQ2 = findViewById(R.id.rgExamQ2);
        rgExamQ3 = findViewById(R.id.rgExamQ3);
        btnSubmitExam = findViewById(R.id.btnSubmitExam);
        btnResetExam = findViewById(R.id.btnResetExam);

        btnSubmitExam.setOnClickListener(v -> {
            if (rgExamQ1.getCheckedRadioButtonId() == -1 ||
                rgExamQ2.getCheckedRadioButtonId() == -1 ||
                rgExamQ3.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Please answer all 3 questions before submitting!", Toast.LENGTH_SHORT).show();
                return;
            }

            int score = 0;
            if (rgExamQ1.getCheckedRadioButtonId() == R.id.rbQ1A) score++;
            if (rgExamQ2.getCheckedRadioButtonId() == R.id.rbQ2B) score++;
            if (rgExamQ3.getCheckedRadioButtonId() == R.id.rbQ3A) score++;

            int percentage = (score * 100) / 3;

            // Toast feedback
            Toast.makeText(this, "Exam Score: " + score + " / 3 (" + percentage + "%)", Toast.LENGTH_SHORT).show();

            // Snackbar feedback
            String feedbackMsg = score == 3 ? "Excellent! Full Score! 🏆" :
                    (score >= 2 ? "Great Job! You Passed. 👍" : "Needs Review! Score is low.");

            Snackbar.make(rootLayout, feedbackMsg + " (Score: " + score + "/3)", Snackbar.LENGTH_LONG)
                    .setAction("RETRY", retryView -> resetExam())
                    .show();
        });

        btnResetExam.setOnClickListener(v -> resetExam());
    }

    private void resetExam() {
        rgExamQ1.clearCheck();
        rgExamQ2.clearCheck();
        rgExamQ3.clearCheck();
        Toast.makeText(this, "Exam reset", Toast.LENGTH_SHORT).show();
    }
}
