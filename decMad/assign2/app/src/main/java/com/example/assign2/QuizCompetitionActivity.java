package com.example.assign2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class QuizCompetitionActivity extends AppCompatActivity {

    private TextView tvQuestionNumber, tvQuestion;
    private RadioGroup rgQuizOptions;
    private RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    private Button btnSubmitAnswer, btnNextQuestion;
    private View rootLayout;

    private int currentQuestionIndex = 0;

    private final String[] questions = {
            "Which lifecycle method is called first when an Android Activity starts?",
            "Which layout arranges child views in a single horizontal or vertical line?",
            "What component is used to show a lightweight popup notification on screen?"
    };

    private final String[][] options = {
            {"onStart()", "onCreate()", "onResume()", "onRestart()"},
            {"RelativeLayout", "FrameLayout", "LinearLayout", "TableLayout"},
            {"Toast", "Dialog", "NotificationManager", "Intent"}
    };

    private final int[] correctAnswers = {1, 2, 0}; // 0-based indices

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_competition);

        rootLayout = findViewById(R.id.rootLayout);
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber);
        tvQuestion = findViewById(R.id.tvQuestion);
        rgQuizOptions = findViewById(R.id.rgQuizOptions);
        rbOption1 = findViewById(R.id.rbOption1);
        rbOption2 = findViewById(R.id.rbOption2);
        rbOption3 = findViewById(R.id.rbOption3);
        rbOption4 = findViewById(R.id.rbOption4);
        btnSubmitAnswer = findViewById(R.id.btnSubmitAnswer);
        btnNextQuestion = findViewById(R.id.btnNextQuestion);

        loadQuestion();

        btnSubmitAnswer.setOnClickListener(v -> {
            int selectedId = rgQuizOptions.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer first!", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedIndex = -1;
            if (selectedId == R.id.rbOption1) selectedIndex = 0;
            else if (selectedId == R.id.rbOption2) selectedIndex = 1;
            else if (selectedId == R.id.rbOption3) selectedIndex = 2;
            else if (selectedId == R.id.rbOption4) selectedIndex = 3;

            if (selectedIndex == correctAnswers[currentQuestionIndex]) {
                Toast.makeText(this, "Correct Answer! 🎉 Well done!", Toast.LENGTH_SHORT).show();
            } else {
                Snackbar.make(rootLayout, "Wrong Answer! ❌ Don't give up.", Snackbar.LENGTH_LONG)
                        .setAction("TRY AGAIN", retryView -> rgQuizOptions.clearCheck())
                        .show();
            }
        });

        btnNextQuestion.setOnClickListener(v -> {
            if (currentQuestionIndex < questions.length - 1) {
                currentQuestionIndex++;
                loadQuestion();
            } else {
                Toast.makeText(this, "You have reached the end of the quiz!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadQuestion() {
        rgQuizOptions.clearCheck();
        tvQuestionNumber.setText("Question " + (currentQuestionIndex + 1) + " of " + questions.length);
        tvQuestion.setText(questions[currentQuestionIndex]);
        rbOption1.setText(options[currentQuestionIndex][0]);
        rbOption2.setText(options[currentQuestionIndex][1]);
        rbOption3.setText(options[currentQuestionIndex][2]);
        rbOption4.setText(options[currentQuestionIndex][3]);
    }
}
