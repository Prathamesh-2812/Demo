package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class QuizAppActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Quiz App");
        setContentView(R.layout.activity_quiz_app);

        View root = findViewById(R.id.rootLayout);
        RadioGroup rgOptions = findViewById(R.id.rgOptions);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            int id = rgOptions.getCheckedRadioButtonId();
            if (id == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.rbOpt2) {
                Snackbar.make(root, "Correct Answer! Java/Kotlin", Snackbar.LENGTH_SHORT).show();
            } else {
                Snackbar.make(root, "Wrong Answer! Try again.", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
}
