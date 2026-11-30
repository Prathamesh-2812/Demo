package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class QuizFeedbackToastActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Quiz Feedback Toast");
        setContentView(R.layout.activity_quiz_feedback_toast);

        RadioGroup rgQuiz = findViewById(R.id.rgQuiz);
        Button btnCheck = findViewById(R.id.btnCheck);

        btnCheck.setOnClickListener(v -> {
            int id = rgQuiz.getCheckedRadioButtonId();
            if (id == -1) {
                Toast.makeText(this, "Select an option first!", Toast.LENGTH_SHORT).show();
            } else {
                RadioButton rb = findViewById(id);
                String feedback = (id == R.id.rb2) ? "Correct! You selected: " + rb.getText() : "Incorrect! You selected: " + rb.getText();
                Toast.makeText(this, feedback, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
